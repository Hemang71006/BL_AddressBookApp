
package com.addressbook.service;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.model.AddressBook;

import java.util.List;

/**
 * Project Name : Address Book Application
 * Module       : Service Interface
 * Author       : Hemang
 * Date         : 03-11-2026
 *
 * Description:
 * Defines operations for managing Address Book contacts.
 */
public interface AddressBookService {

    // Retrieve all stored contacts
    List<AddressBook> getAllContacts();

    // Retrieve a contact by its unique ID
    AddressBook getContactById(int id);

    // Create and store a new contact from the provided DTO
    AddressBook createContact(AddressBookDTO addressBookDTO);

    // Update an existing contact identified by its ID using the provided DTO
    AddressBook updateContact(int id, AddressBookDTO addressBookDTO);

    // Delete a contact by its unique ID
    boolean deleteContact(int id);
}
