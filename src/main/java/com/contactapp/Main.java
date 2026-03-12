package com.contactapp;


import com.contactapp.service.ContactArrayService;
import com.contactapp.service.ContactMapService;
import com.contactapp.util.ConsoleHelper;

public class Main {

    public static void main(String[] args) {

        ContactArrayService arrayService = new ContactArrayService();
        ContactMapService mapService = new ContactMapService();

        while (true) {

            System.out.println("\nContact Manager");
            System.out.println("1 Add");
            System.out.println("2 List");
            System.out.println("3 Search");
            System.out.println("4 Update");
            System.out.println("5 Delete");
            System.out.println("6 Exit");

            int choice = ConsoleHelper.readInt("Choose: ");

            switch (choice) {

                case 1 -> {

                    String name = ConsoleHelper.readLine("Name: ");
                    String mobile = ConsoleHelper.readLine("Mobile: ");

                    boolean addedArray = arrayService.addContact(name, mobile);
                    boolean addedMap = mapService.addContact(name, mobile);

                    if (addedArray && addedMap) {
                        System.out.println("Contact added successfully.");
                    }
                }

                case 2 -> {
                    System.out.println("\nArray Contacts:");
                    arrayService.listContacts();

                    System.out.println("\nMap Contacts:");
                    mapService.listContacts();
                }

                case 3 -> {
                    String name = ConsoleHelper.readLine("Search name: ");
                    System.out.println("Array -> " + arrayService.searchContact(name));
                    System.out.println("Map -> " + mapService.searchContact(name));
                }

                case 4 -> {
                    String name = ConsoleHelper.readLine("Name: ");
                    String mobile = ConsoleHelper.readLine("New mobile: ");

                    arrayService.updateContact(name, mobile);
                    mapService.updateContact(name, mobile);
                }

                case 5 -> {
                    String name = ConsoleHelper.readLine("Name: ");

                    arrayService.deleteContact(name);
                    mapService.deleteContact(name);
                }

                case 6 -> {
                    System.exit(0);
                }

                default -> System.out.println("Invalid choice");
            }
        }
    }
}
