package com.acme.cxf;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.acme.cxf.impl.HelloServiceImpl;
import com.acme.cxf.model.Person;
import jakarta.xml.bind.JAXBContext;
import java.io.StringWriter;
import org.junit.jupiter.api.Test;

class HelloServiceImplTest {
    private final HelloServiceImpl service = new HelloServiceImpl();

    @Test
    void returnsExpectedGreeting() {
        assertEquals("Bonjour, Karim", service.sayHello("Karim"));
        assertEquals("Bonjour, inconnu", service.sayHello(null));
    }

    @Test
    void returnsAndSerializesPersonWithJaxb() throws Exception {
        Person person = service.findPersonById("P-777");
        assertEquals("P-777", person.getId());
        assertEquals("Ada Lovelace", person.getName());
        assertEquals(36, person.getAge());

        StringWriter xml = new StringWriter();
        JAXBContext.newInstance(Person.class).createMarshaller().marshal(person, xml);
        String result = xml.toString();
        org.junit.jupiter.api.Assertions.assertTrue(result.contains("<Person>"));
        org.junit.jupiter.api.Assertions.assertTrue(result.contains("<name>Ada Lovelace</name>"));
    }
}
