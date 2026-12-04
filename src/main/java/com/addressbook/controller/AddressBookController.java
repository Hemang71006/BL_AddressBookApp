
package com.addressbook.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Project Name : Address Book Application
 * Module       : REST Controller
 * Author       : Hemang
 * Date         : 03-11-2026
 *
 * Description:
 * Handles REST requests for the Address Book application and returns JSON responses.
 */
@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    // In-memory storage for contacts during Section 1 UC2
    private final List<Map<String, Object>> contacts = new ArrayList<>();

    // Auto-increment counter for generating unique contact IDs
    private int nextId = 1;

    // GET - Welcome message
    @GetMapping("/hello")
    public ResponseEntity<String> sayHello() {
        return ResponseEntity.ok("Welcome to Address Book Application!");
    }

    // GET - Retrieve all contacts stored in memory
    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllContacts() {
        return ResponseEntity.ok(contacts);
    }

    // GET - Retrieve a contact by its unique ID
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getContactById(@PathVariable int id) {

        for (Map<String, Object> contact : contacts) {
            Object contactId = contact.get("id");
            if (contactId instanceof Integer && (Integer) contactId == id) {
                return ResponseEntity.ok(contact);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // POST - Create a new contact from the request body
    @PostMapping("/create")
    public ResponseEntity<Map<String, Object>> createContact(
            @RequestBody Map<String, Object> contact) {

        Map<String, Object> newContact = new HashMap<>();
        newContact.put("id", nextId++);
        newContact.putAll(contact);

        contacts.add(newContact);

        return ResponseEntity.status(HttpStatus.CREATED).body(newContact);
    }

    // PUT - Update an existing contact identified by its ID
    @PutMapping("/update/{id}")
    public ResponseEntity<Map<String, Object>> updateContact(
            @PathVariable int id,
            @RequestBody Map<String, Object> contact) {

        for (Map<String, Object> existing : contacts) {
            Object contactId = existing.get("id");
            if (contactId instanceof Integer && (Integer) contactId == id) {
                existing.putAll(contact);
                existing.put("id", id);
                return ResponseEntity.ok(existing);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE - Remove a contact by its unique ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable int id) {

        boolean removed = contacts.removeIf(contact -> {
            Object contactId = contact.get("id");
            return contactId instanceof Integer && (Integer) contactId == id;
        });

        if (!removed) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Contact not found with ID: " + id);
        }

        return ResponseEntity.ok("Contact deleted successfully with ID: " + id);
    }
}
