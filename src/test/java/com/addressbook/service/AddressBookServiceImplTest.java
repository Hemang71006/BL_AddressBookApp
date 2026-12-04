
package com.addressbook.service;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.model.AddressBook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Address Book Application
 * Module       : Service Implementation Testing
 * Author       : Hemang
 * Date         : 03-11-2026
 *
 * Description:
 * Tests CRUD operations performed by AddressBookServiceImpl.
 * Temporary tests for Section 2 UC2 - service layer introduction without real storage.
 */
class AddressBookServiceImplTest {

    private AddressBookServiceImpl addressBookService;

    @BeforeEach
    void setUp() {
        addressBookService = new AddressBookServiceImpl();
    }

    // Test GET all contacts returns an empty list (temporary UC2 behavior)
    @Test
    void shouldReturnEmptyListInitially() {

        List<AddressBook> contacts = addressBookService.getAllContacts();

        assertTrue(contacts.isEmpty());
    }

    // Test GET contact by ID returns null (temporary UC2 behavior)
    @Test
    void shouldReturnNullForAnyId() {

        AddressBook contact = addressBookService.getContactById(1);

        assertNull(contact);
    }

    // Test POST - Create contact returns null (temporary UC2 behavior)
    @Test
    void shouldReturnNullWhenCreatingContact() {

        AddressBook contact = addressBookService.createContact(
                new AddressBookDTO("Rahul", "Sharma", "9876543210")
        );

        assertNull(contact);
    }

    // Test PUT - Update contact returns null (temporary UC2 behavior)
    @Test
    void shouldReturnNullWhenUpdatingContact() {

        AddressBook updatedContact = addressBookService.updateContact(
                1,
                new AddressBookDTO("Amit", "Kumar", "9123456780")
        );

        assertNull(updatedContact);
    }

    // Test DELETE - Delete contact returns false (temporary UC2 behavior)
    @Test
    void shouldReturnFalseWhenDeletingContact() {

        boolean deleted = addressBookService.deleteContact(1);

        assertFalse(deleted);
    }
}
