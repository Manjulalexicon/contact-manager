package com.contactapp.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContactMapServiceTest {

    @Test
    void testAddContact() {

        ContactMapService service = new ContactMapService();

        service.addContact("John", "123");

        assertEquals(1, service.size());
    }

    @Test
    void testSearchContact() {

        ContactMapService service = new ContactMapService();

        service.addContact("Anna", "555");

        assertEquals("555", service.searchContact("Anna"));
    }

    @Test
    void testDeleteContact() {

        ContactMapService service = new ContactMapService();

        service.addContact("Mike", "999");

        assertTrue(service.deleteContact("Mike"));
    }
    @Test
    void testDuplicateContact() {

        ContactMapService service = new ContactMapService();

        service.addContact("John", "123");

        boolean result = service.addContact("John", "999");

        assertFalse(result);
    }
}