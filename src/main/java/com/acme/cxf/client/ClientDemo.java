package com.acme.cxf.client;

import com.acme.cxf.Server;
import com.acme.cxf.api.HelloService;
import jakarta.xml.ws.Service;
import java.net.URI;
import javax.xml.namespace.QName;

public final class ClientDemo {
    private ClientDemo() {
    }

    public static void main(String[] args) throws Exception {
        Service service = Service.create(
                URI.create(Server.ADDRESS + "?wsdl").toURL(),
                new QName(HelloService.NAMESPACE, "HelloService")
        );
        HelloService port = service.getPort(HelloService.class);

        System.out.println(port.sayHello("ClientJava"));
        System.out.println(port.findPersonById("P-777").getName());
    }
}
