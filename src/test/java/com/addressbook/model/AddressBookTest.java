
package com.addressbook.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Address Book Application
 * Module       : Model Testing
 * Author       : Hemang
 * Date         : 03-11-2026
 *
 * Description:
 * Tests the AddressBook model constructors, fields, and accessors.
 */
class AddressBookTest {

    // Test default constructor initializes fields to default values
    @Test
    void shouldCreateContactWithDefaultConstructor() {

        AddressBook contact = new AddressBook();

        assertEquals(0, contact.getId());
        assertNull(contact.getFirstName());
        assertNull(contact.getLastName());
        assertNull(contact.getPhoneNumber());
    }

    // Test parameterized constructor sets all fields
    @Test
    void shouldCreateContactWithParameterizedConstructor() {

        AddressBook contact = new AddressBook(
                1, "Hemang", "Sharma", "9876543210"
        );

        assertEquals(1, contact.getId());
        assertEquals("Hemang", contact.getFirstName());
        assertEquals("Sharma", contact.getLastName());
        assertEquals("9876543210", contact.getPhoneNumber());
    }

    // Test setters update every contact field
    @Test
    void shouldUpdateContactFieldsUsingSetters() {

        AddressBook contact = new AddressBook();

        contact.setId(5);
        contact.setFirstName("Rahul");
        contact.setLastName("Kumar");
        contact.setPhoneNumber("9123456780");

        assertEquals(5, contact.getId());
        assertEquals("Rahul", contact.getFirstName());
        assertEquals("Kumar", contact.getLastName());
        assertEquals("9123456780", contact.getPhoneNumber());
    }

    // Test phone number remains a String with leading zeros
    @Test
    void shouldPreservePhoneNumberWithLeadingZeros() {

        AddressBook contact = new AddressBook(
                1, "Amit", "Verma", "0987654321"
        );

        assertEquals("0987654321", contact.getPhoneNumber());
    }

    // Test null field values are accepted
    @Test
    void shouldAcceptNullFieldValues() {

        AddressBook contact = new AddressBook(1, null, null, null);

        assertNull(contact.getFirstName());
        assertNull(contact.getLastName());
        assertNull(contact.getPhoneNumber());
    }

    // Test empty string field values are accepted
    @Test
    void shouldAcceptEmptyStringFieldValues() {

        AddressBook contact = new AddressBook(1, "", "", "");

        assertEquals("", contact.getFirstName());
        assertEquals("", contact.getLastName());
        assertEquals("", contact.getPhoneNumber());
    }

    // Test separate contact instances do not share state
    @Test
    void shouldKeepSeparateContactsIndependent() {

        AddressBook first = new AddressBook(
                1, "Hemang", "Sharma", "9876543210"
        );
        AddressBook second = new AddressBook(
                2, "Rahul", "Kumar", "9123456780"
        );

        first.setFirstName("Amit");

        assertEquals("Amit", first.getFirstName());
        assertEquals("Rahul", second.getFirstName());
        assertEquals(2, second.getId());
    }
}
