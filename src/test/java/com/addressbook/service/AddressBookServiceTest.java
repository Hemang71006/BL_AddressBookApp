
package com.addressbook.service;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.model.AddressBook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Address Book Application
 * Module       : Service Testing
 * Author       : Hemang
 * Date         : 03-11-2026
 *
 * Description:
 * Tests the AddressBookService interface behavior through its implementation.
 * Temporary tests for Section 2 UC2 - service layer introduction without real storage.
 */
class AddressBookServiceTest {

    private AddressBookService addressBookService;

    // Create a fresh service implementation for every test
    @BeforeEach
    void setUp() {
        addressBookService = new AddressBookServiceImpl();
    }

    // Test getAllContacts returns an empty list (temporary UC2 behavior)
    @Test
    void shouldReturnEmptyListInitially() {

        var contacts = addressBookService.getAllContacts();

        assertTrue(contacts.isEmpty());
    }

    // Test createContact returns null (temporary UC2 behavior - no real storage)
    @Test
    void shouldReturnNullWhenCreatingContact() {

        AddressBook contact = addressBookService.createContact(
                new AddressBookDTO("Hemang", "Sharma", "9876543210")
        );

        assertNull(contact);
    }

    // Test getContactById returns null (temporary UC2 behavior)
    @Test
    void shouldReturnNullForAnyId() {

        AddressBook contact = addressBookService.getContactById(1);

        assertNull(contact);
    }

    // Test updateContact returns null (temporary UC2 behavior)
    @Test
    void shouldReturnNullWhenUpdatingContact() {

        AddressBook updated = addressBookService.updateContact(
                1,
                new AddressBookDTO("Amit", "Sharma", "2222222222")
        );

        assertNull(updated);
    }

    // Test deleteContact returns false (temporary UC2 behavior)
    @Test
    void shouldReturnFalseWhenDeletingContact() {

        boolean deleted = addressBookService.deleteContact(1);

        assertFalse(deleted);
    }
}
