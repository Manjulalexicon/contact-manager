package com.contactapp.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContactArrayServiceTest {

    @Test
    void testAddContact() {

        ContactArrayService service = new ContactArrayService();

        service.addContact("John", "123");

        assertEquals(1, service.getSize());
    }

    @Test
    void testSearchContact() {

        ContactArrayService service = new ContactArrayService();

        service.addContact("Anna", "555");

        assertEquals("Anna|555", service.searchContact("Anna"));
    }

    @Test
    void testDeleteContact() {

        ContactArrayService service = new ContactArrayService();

        service.addContact("Mike", "999");

        assertTrue(service.deleteContact("Mike"));
    }

    @Test
    void testDuplicateContact() {

        ContactArrayService service = new ContactArrayService();

        service.addContact("John", "123");

        boolean result = service.addContact("John", "999");

        assertFalse(result);
    }

}