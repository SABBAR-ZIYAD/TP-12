package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import com.acme.cxf.security.UTPasswordCallback;
import java.util.HashMap;
import java.util.Map;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;
import org.apache.wss4j.common.ConfigurationConstants;
import org.apache.wss4j.dom.WSConstants;

public final class SecureServer {
    public static final String ADDRESS = "http://localhost:8080/services/hello-secure";

    private SecureServer() {
    }

    public static org.apache.cxf.endpoint.Server create(String address) {
        Map<String, Object> properties = new HashMap<>();
        properties.put(ConfigurationConstants.ACTION, ConfigurationConstants.USERNAME_TOKEN);
        properties.put(ConfigurationConstants.PASSWORD_TYPE, WSConstants.PW_TEXT);
        properties.put(
                ConfigurationConstants.PW_CALLBACK_REF,
                new UTPasswordCallback(Map.of("student", "secret123"))
        );

        JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
        factory.setServiceClass(HelloServiceImpl.class);
        factory.setServiceBean(new HelloServiceImpl());
        factory.setAddress(address);
        factory.getInInterceptors().add(new WSS4JInInterceptor(properties));
        return factory.create();
    }

    public static void main(String[] args) {
        create(ADDRESS);
        System.out.println("Service SOAP sécurisé démarré (UsernameToken/PasswordText).");
        System.out.println("WSDL : " + ADDRESS + "?wsdl");
    }
}
