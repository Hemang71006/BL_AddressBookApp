
package com.addressbook.service;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.model.AddressBook;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * Project Name : Address Book Application
 * Module       : Service Implementation
 * Author       : Hemang
 * Date         : 03-11-2026
 *
 * Description:
 * Manages Address Book contacts. Temporary stub implementation for Section 2 UC2
 * - service layer introduction without real storage. Real CRUD with ArrayList
 * is implemented in Section 2 UC3.
 */
@Service
public class AddressBookServiceImpl implements AddressBookService {

    // GET - Retrieve all contacts (temporary: returns empty list in UC2)
    @Override
    public List<AddressBook> getAllContacts() {

        return Collections.emptyList();
    }

    // GET - Retrieve contact by ID (temporary: returns null in UC2)
    @Override
    public AddressBook getContactById(int id) {

        return null;
    }

    // POST - Create a new contact (temporary: returns null in UC2 - no storage)
    @Override
    public AddressBook createContact(AddressBookDTO addressBookDTO) {

        return null;
    }

    // PUT - Update an existing contact (temporary: returns null in UC2)
    @Override
    public AddressBook updateContact(int id, AddressBookDTO addressBookDTO) {

        return null;
    }

    // DELETE - Delete contact by ID (temporary: returns false in UC2)
    @Override
    public boolean deleteContact(int id) {

        return false;
    }
}
