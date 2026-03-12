package com.contactapp.service;

import java.util.Arrays;

public class ContactArrayService {

    private String[] contacts = new String[5];
    private int size = 0;

    public boolean addContact(String name, String mobile) {

        // Check duplicate
        if (isDuplicate(name)) {
            System.out.println("Contact with name '" + name + "' already exists. Duplicate rejected.");
            return false;
        }

        if (size == contacts.length) {
            resize();
        }

        contacts[size++] = name + "|" + mobile;

        return true;
    }

    private boolean isDuplicate(String name) {

        for (int i = 0; i < size; i++) {

            if (contacts[i].startsWith(name + "|")) {
                return true;
            }
        }

        return false;
    }

    private void resize() {
        contacts = Arrays.copyOf(contacts, contacts.length * 2);
    }

    public void listContacts() {

        if (size == 0) {
            System.out.println("No contacts found.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(contacts[i]);
        }
    }

    public String searchContact(String name) {

        for (int i = 0; i < size; i++) {

            if (contacts[i].startsWith(name + "|")) {
                return contacts[i];
            }
        }

        return null;
    }

    public boolean updateContact(String name, String newMobile) {

        for (int i = 0; i < size; i++) {

            if (contacts[i].startsWith(name + "|")) {
                contacts[i] = name + "|" + newMobile;
                return true;
            }
        }

        System.out.println("Contact not found.");
        return false;
    }

    public boolean deleteContact(String name) {

        for (int i = 0; i < size; i++) {

            if (contacts[i].startsWith(name + "|")) {

                for (int j = i; j < size - 1; j++) {
                    contacts[j] = contacts[j + 1];
                }

                contacts[--size] = null;

                return true;
            }
        }

        System.out.println("Contact not found.");
        return false;
    }

    public int getSize() {
        return size;
    }
}