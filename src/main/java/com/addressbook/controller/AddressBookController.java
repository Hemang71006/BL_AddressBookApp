
package com.addressbook.controller;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.model.AddressBook;
import com.addressbook.service.AddressBookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Project Name : Address Book Application
 * Module       : REST Controller
 * Author       : Hemang
 * Date         : 03-11-2026
 *
 * Description:
 * Handles REST requests for the Address Book application and delegates business logic to the Service.
 */
@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    private final AddressBookService addressBookService;

    // Constructor Injection
    public AddressBookController(AddressBookService addressBookService) {
        this.addressBookService = addressBookService;
    }

    // GET - Welcome message
    @GetMapping("/hello")
    public ResponseEntity<String> sayHello() {
        return ResponseEntity.ok("Welcome to Address Book Application!");
    }

    // GET - Retrieve all contacts by delegating to the Service
    @GetMapping
    public ResponseEntity<List<AddressBook>> getAllContacts() {

        List<AddressBook> contacts = addressBookService.getAllContacts();

        return ResponseEntity.ok(contacts);
    }

    // GET - Retrieve a contact by its unique ID via the Service
    @GetMapping("/{id}")
    public ResponseEntity<AddressBook> getContactById(@PathVariable int id) {

        AddressBook contact = addressBookService.getContactById(id);

        if (contact == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(contact);
    }

    // POST - Create a new contact from the provided DTO via the Service
    @PostMapping("/create")
    public ResponseEntity<AddressBook> createContact(
            @RequestBody AddressBookDTO addressBookDTO) {

        AddressBook contact = addressBookService.createContact(addressBookDTO);

        if (contact == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(contact);
    }

    // PUT - Update an existing contact identified by its ID via the Service
    @PutMapping("/update/{id}")
    public ResponseEntity<AddressBook> updateContact(
            @PathVariable int id,
            @RequestBody AddressBookDTO addressBookDTO) {

        AddressBook contact = addressBookService.updateContact(id, addressBookDTO);

        if (contact == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(contact);
    }

    // DELETE - Remove a contact by its unique ID via the Service
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable int id) {

        boolean deleted = addressBookService.deleteContact(id);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Contact not found with ID: " + id);
        }

        return ResponseEntity.ok("Contact deleted successfully with ID: " + id);
    }
}
