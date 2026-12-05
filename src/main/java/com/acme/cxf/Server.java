package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;

public final class Server {
    public static final String ADDRESS = "http://localhost:8080/services/hello";

    private Server() {
    }

    public static void main(String[] args) {
        JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
        factory.setServiceClass(HelloServiceImpl.class);
        factory.setServiceBean(new HelloServiceImpl());
        factory.setAddress(ADDRESS);
        factory.create();
        System.out.println("Service SOAP démarré.");
        System.out.println("WSDL : " + ADDRESS + "?wsdl");
    }
}
