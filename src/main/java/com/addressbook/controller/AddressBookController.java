
package com.addressbook.controller;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.model.AddressBook;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Project Name : Address Book Application
 * Module       : REST Controller
 * Author       : Hemang
 * Date         : 03-11-2026
 *
 * Description:
 * Handles REST requests for the Address Book application using DTO and Model.
 */
@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    // In-memory storage for contacts during Section 1 UC2
    private final List<AddressBook> contacts = new ArrayList<>();

    // Auto-increment counter for generating unique contact IDs
    private int nextId = 1;

    // GET - Welcome message
    @GetMapping("/hello")
    public ResponseEntity<String> sayHello() {
        return ResponseEntity.ok("Welcome to Address Book Application!");
    }

    // GET - Retrieve all contacts stored in memory
    @GetMapping
    public ResponseEntity<List<AddressBook>> getAllContacts() {
        return ResponseEntity.ok(contacts);
    }

    // GET - Retrieve a contact by its unique ID
    @GetMapping("/{id}")
    public ResponseEntity<AddressBook> getContactById(@PathVariable int id) {

        for (AddressBook contact : contacts) {
            if (contact.getId() == id) {
                return ResponseEntity.ok(contact);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // POST - Create a new contact from the provided DTO
    @PostMapping("/create")
    public ResponseEntity<AddressBook> createContact(
            @RequestBody AddressBookDTO addressBookDTO) {

        AddressBook contact = new AddressBook(
                nextId++,
                addressBookDTO.getFirstName(),
                addressBookDTO.getLastName(),
                addressBookDTO.getPhoneNumber()
        );

        contacts.add(contact);

        return ResponseEntity.status(HttpStatus.CREATED).body(contact);
    }

    // PUT - Update an existing contact identified by its ID using the provided DTO
    @PutMapping("/update/{id}")
    public ResponseEntity<AddressBook> updateContact(
            @PathVariable int id,
            @RequestBody AddressBookDTO addressBookDTO) {

        for (AddressBook existing : contacts) {
            if (existing.getId() == id) {
                existing.setFirstName(addressBookDTO.getFirstName());
                existing.setLastName(addressBookDTO.getLastName());
                existing.setPhoneNumber(addressBookDTO.getPhoneNumber());
                return ResponseEntity.ok(existing);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE - Remove a contact by its unique ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable int id) {

        boolean removed = contacts.removeIf(contact -> contact.getId() == id);

        if (!removed) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Contact not found with ID: " + id);
        }

        return ResponseEntity.ok("Contact deleted successfully with ID: " + id);
    }
}
