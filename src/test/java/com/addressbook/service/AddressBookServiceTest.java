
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
 * Real CRUD tests for Section 2 UC3.
 */
class AddressBookServiceTest {

    private AddressBookService addressBookService;

    // Create a fresh service implementation for every test
    @BeforeEach
    void setUp() {
        addressBookService = new AddressBookServiceImpl();
    }

    // Test getAllContacts returns an empty list when no contacts exist
    @Test
    void shouldReturnEmptyListInitially() {

        var contacts = addressBookService.getAllContacts();

        assertTrue(contacts.isEmpty());
    }

    // Test createContact stores a new contact and assigns an ID
    @Test
    void shouldCreateContactAndAssignId() {

        AddressBook contact = addressBookService.createContact(
                new AddressBookDTO("Hemang", "Sharma", "9876543210")
        );

        assertNotNull(contact);
        assertEquals(1, contact.getId());
        assertEquals("Hemang", contact.getFirstName());
        assertFalse(addressBookService.getAllContacts().isEmpty());
    }

    // Test getContactById returns the created contact
    @Test
    void shouldReturnContactById() {

        AddressBook created = addressBookService.createContact(
                new AddressBookDTO("Rahul", "Kumar", "9123456780")
        );

        AddressBook found = addressBookService.getContactById(created.getId());

        assertNotNull(found);
        assertEquals("Rahul", found.getFirstName());
        assertEquals("Kumar", found.getLastName());
    }

    // Test getContactById returns null for a missing ID
    @Test
    void shouldReturnNullForMissingId() {

        AddressBook contact = addressBookService.getContactById(999);

        assertNull(contact);
    }

    // Test updateContact modifies an existing contact's details
    @Test
    void shouldUpdateExistingContact() {

        AddressBook created = addressBookService.createContact(
                new AddressBookDTO("Amit", "Verma", "1111111111")
        );

        AddressBook updated = addressBookService.updateContact(
                created.getId(),
                new AddressBookDTO("Amit", "Sharma", "2222222222")
        );

        assertNotNull(updated);
        assertEquals("Sharma", updated.getLastName());
        assertEquals("2222222222", updated.getPhoneNumber());
    }

    // Test updateContact returns null when the ID does not exist
    @Test
    void shouldReturnNullWhenUpdatingMissingId() {

        AddressBook updated = addressBookService.updateContact(
                999,
                new AddressBookDTO("Amit", "Sharma", "2222222222")
        );

        assertNull(updated);
    }

    // Test deleteContact removes an existing contact and returns true
    @Test
    void shouldDeleteExistingContact() {

        AddressBook created = addressBookService.createContact(
                new AddressBookDTO("Neha", "Singh", "3333333333")
        );

        boolean deleted = addressBookService.deleteContact(created.getId());

        assertTrue(deleted);
        assertTrue(addressBookService.getAllContacts().isEmpty());
    }

    // Test deleteContact returns false when the ID does not exist
    @Test
    void shouldReturnFalseWhenDeletingMissingId() {

        boolean deleted = addressBookService.deleteContact(999);

        assertFalse(deleted);
    }
}
