
package com.addressbook.service;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.model.AddressBook;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Project Name : Address Book Application
 * Module       : Service Implementation
 * Author       : Hemang
 * Date         : 03-11-2026
 *
 * Description:
 * Manages Address Book contacts using an in-memory ArrayList.
 * Real CRUD operations implemented for Section 2 UC3.
 */
@Service
public class AddressBookServiceImpl implements AddressBookService {

    // Stores all contacts in memory
    private final List<AddressBook> addressBookList = new ArrayList<>();

    // Generates unique IDs for contacts
    private int nextId = 1;

    // GET - Retrieve all contacts stored in memory
    @Override
    public List<AddressBook> getAllContacts() {

        return new ArrayList<>(addressBookList);
    }

    // GET - Retrieve contact by its unique ID
    @Override
    public AddressBook getContactById(int id) {

        for (AddressBook contact : addressBookList) {
            if (contact.getId() == id) {
                return contact;
            }
        }

        return null;
    }

    // POST - Create a new contact with a unique ID and store it
    @Override
    public AddressBook createContact(AddressBookDTO addressBookDTO) {

        AddressBook contact = new AddressBook(
                nextId++,
                addressBookDTO.getFirstName(),
                addressBookDTO.getLastName(),
                addressBookDTO.getPhoneNumber()
        );

        addressBookList.add(contact);

        return contact;
    }

    // PUT - Update an existing contact identified by its ID
    @Override
    public AddressBook updateContact(int id, AddressBookDTO addressBookDTO) {

        AddressBook existingContact = getContactById(id);

        if (existingContact == null) {
            return null;
        }

        existingContact.setFirstName(addressBookDTO.getFirstName());
        existingContact.setLastName(addressBookDTO.getLastName());
        existingContact.setPhoneNumber(addressBookDTO.getPhoneNumber());

        return existingContact;
    }

    // DELETE - Remove a contact by its unique ID
    @Override
    public boolean deleteContact(int id) {

        return addressBookList.removeIf(contact -> contact.getId() == id);
    }
}
