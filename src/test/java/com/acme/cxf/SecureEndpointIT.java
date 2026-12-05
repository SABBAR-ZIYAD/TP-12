package com.acme.cxf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.acme.cxf.api.HelloService;
import jakarta.xml.ws.Service;
import jakarta.xml.ws.WebServiceException;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import javax.xml.namespace.QName;
import org.apache.cxf.endpoint.Client;
import org.apache.cxf.frontend.ClientProxy;
import org.apache.cxf.ws.security.wss4j.WSS4JOutInterceptor;
import org.apache.wss4j.common.ConfigurationConstants;
import org.apache.wss4j.dom.WSConstants;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class SecureEndpointIT {
    private static final String ADDRESS = "http://localhost:18080/services/hello-secure";
    private static org.apache.cxf.endpoint.Server server;

    @BeforeAll
    static void startServer() {
        server = SecureServer.create(ADDRESS);
    }

    @AfterAll
    static void stopServer() {
        if (server != null) {
            server.destroy();
        }
    }

    @Test
    void rejectsRequestWithoutUsernameToken() throws Exception {
        HelloService port = createPort();
        assertThrows(WebServiceException.class, () -> port.sayHello("Karim"));
    }

    @Test
    void acceptsValidUsernameToken() throws Exception {
        HelloService port = createPort();
        Map<String, Object> properties = new HashMap<>();
        properties.put(ConfigurationConstants.ACTION, ConfigurationConstants.USERNAME_TOKEN);
        properties.put(ConfigurationConstants.USER, "student");
        properties.put(ConfigurationConstants.PASSWORD_TYPE, WSConstants.PW_TEXT);
        properties.put(ConfigurationConstants.PW_CALLBACK_REF, new ClientPasswordCallback("secret123"));

        Client client = ClientProxy.getClient(port);
        client.getOutInterceptors().add(new WSS4JOutInterceptor(properties));

        assertEquals("Bonjour, Karim", port.sayHello("Karim"));
        assertEquals("Ada Lovelace", port.findPersonById("P-777").getName());
    }

    private static HelloService createPort() throws Exception {
        Service service = Service.create(
                URI.create(ADDRESS + "?wsdl").toURL(),
                new QName(HelloService.NAMESPACE, "HelloService")
        );
        return service.getPort(HelloService.class);
    }
}
