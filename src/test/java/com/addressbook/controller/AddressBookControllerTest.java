
package com.addressbook.controller;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.model.AddressBook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Project Name : Address Book Application
 * Module       : Controller Testing
 * Author       : Hemang
 * Date         : 03-11-2026
 *
 * Description:
 * Tests Address Book REST endpoints using DTO and Model with a standalone controller setup.
 */
class AddressBookControllerTest {

    private MockMvc mockMvc;

    // Set up a fresh controller instance before every test so tests stay independent
    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new AddressBookController()).build();
    }

    // Test welcome API returns success with the expected message
    @Test
    void shouldReturnWelcomeMessage() throws Exception {

        mockMvc.perform(get("/addressbook/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Welcome to Address Book Application!"));
    }

    // Test GET all contacts returns an empty list when no contacts exist
    @Test
    void shouldReturnEmptyListWhenNoContactsExist() throws Exception {

        mockMvc.perform(get("/addressbook"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    // Test POST creates a new contact from the DTO and returns 201 Created
    @Test
    void shouldCreateContact() throws Exception {

        mockMvc.perform(post("/addressbook/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "firstName": "Hemang",
                                    "lastName": "Sharma",
                                    "phoneNumber": "9876543210"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Hemang"));
    }

    // Test GET all contacts returns the created contact
    @Test
    void shouldGetAllContacts() throws Exception {

        mockMvc.perform(post("/addressbook/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "firstName": "Rahul",
                                    "lastName": "Kumar",
                                    "phoneNumber": "9123456780"
                                }
                                """))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/addressbook"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].firstName").value("Rahul"));
    }

    // Test GET contact by valid ID returns the contact
    @Test
    void shouldGetContactById() throws Exception {

        mockMvc.perform(post("/addressbook/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "firstName": "Amit",
                                    "lastName": "Verma",
                                    "phoneNumber": "1111111111"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));

        mockMvc.perform(get("/addressbook/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Amit"));
    }

    // Test GET contact with invalid ID returns 404
    @Test
    void shouldReturn404ForInvalidContactId() throws Exception {

        mockMvc.perform(get("/addressbook/999"))
                .andExpect(status().isNotFound());
    }

    // Test PUT updates an existing contact using the DTO
    @Test
    void shouldUpdateContact() throws Exception {

        mockMvc.perform(post("/addressbook/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "firstName": "Neha",
                                    "lastName": "Singh",
                                    "phoneNumber": "2222222222"
                                }
                                """))
                .andExpect(status().isCreated());

        mockMvc.perform(put("/addressbook/update/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "firstName": "Neha",
                                    "lastName": "Sharma",
                                    "phoneNumber": "3333333333"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastName").value("Sharma"))
                .andExpect(jsonPath("$.phoneNumber").value("3333333333"));
    }

    // Test PUT with missing ID returns 404
    @Test
    void shouldReturn404WhenUpdatingMissingContact() throws Exception {

        mockMvc.perform(put("/addressbook/update/50")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "firstName": "X",
                                    "lastName": "Y",
                                    "phoneNumber": "123"
                                }
                                """))
                .andExpect(status().isNotFound());
    }

    // Test DELETE removes an existing contact
    @Test
    void shouldDeleteContact() throws Exception {

        mockMvc.perform(post("/addressbook/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "firstName": "Vikas",
                                    "lastName": "Rao",
                                    "phoneNumber": "4444444444"
                                }
                                """))
                .andExpect(status().isCreated());

        mockMvc.perform(delete("/addressbook/delete/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Contact deleted successfully with ID: 1"));

        mockMvc.perform(get("/addressbook"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    // Test DELETE with missing ID returns 404
    @Test
    void shouldReturn404WhenDeletingMissingContact() throws Exception {

        mockMvc.perform(delete("/addressbook/delete/999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Contact not found with ID: 999"));
    }
}
