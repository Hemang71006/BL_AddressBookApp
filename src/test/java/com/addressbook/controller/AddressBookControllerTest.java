
package com.addressbook.controller;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.model.AddressBook;
import com.addressbook.service.AddressBookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Project Name : Address Book Application
 * Module       : Controller Testing
 * Author       : Hemang
 * Date         : 03-11-2026
 *
 * Description:
 * Tests Address Book REST endpoints using MockMvc with a mocked Service injected via constructor.
 */
class AddressBookControllerTest {

    private MockMvc mockMvc;

    private AddressBookService addressBookService;

    // Set up a fresh controller and mocked service before every test so tests stay independent
    @BeforeEach
    void setUp() {

        addressBookService = mock(AddressBookService.class);

        AddressBookController controller = new AddressBookController(addressBookService);

        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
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

        when(addressBookService.getAllContacts()).thenReturn(List.of());

        mockMvc.perform(get("/addressbook"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));

        verify(addressBookService).getAllContacts();
    }

    // Test GET all contacts returns the stored contacts
    @Test
    void shouldGetAllContacts() throws Exception {

        when(addressBookService.getAllContacts()).thenReturn(List.of(
                new AddressBook(1, "Hemang", "Sharma", "9876543210"),
                new AddressBook(2, "Rahul", "Kumar", "9123456780")
        ));

        mockMvc.perform(get("/addressbook"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].firstName").value("Hemang"))
                .andExpect(jsonPath("$[1].firstName").value("Rahul"));

        verify(addressBookService).getAllContacts();
    }

    // Test POST creates a new contact from the DTO and returns 201 Created
    @Test
    void shouldCreateContact() throws Exception {

        when(addressBookService.createContact(any(AddressBookDTO.class)))
                .thenReturn(new AddressBook(1, "Rahul", "Sharma", "9876543210"));

        mockMvc.perform(post("/addressbook/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "firstName": "Rahul",
                                    "lastName": "Sharma",
                                    "phoneNumber": "9876543210"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Rahul"));

        verify(addressBookService).createContact(any(AddressBookDTO.class));
    }

    // Test GET contact by valid ID returns the contact
    @Test
    void shouldGetContactById() throws Exception {

        when(addressBookService.getContactById(1))
                .thenReturn(new AddressBook(1, "Hemang", "Sharma", "9876543210"));

        mockMvc.perform(get("/addressbook/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Hemang"));

        verify(addressBookService).getContactById(1);
    }

    // Test GET contact with invalid ID returns 404
    @Test
    void shouldReturn404ForInvalidContactId() throws Exception {

        when(addressBookService.getContactById(100)).thenReturn(null);

        mockMvc.perform(get("/addressbook/100"))
                .andExpect(status().isNotFound());
    }

    // Test PUT updates an existing contact using the DTO
    @Test
    void shouldUpdateContact() throws Exception {

        when(addressBookService.updateContact(
                eq(1), any(AddressBookDTO.class)))
                .thenReturn(new AddressBook(1, "Amit", "Kumar", "9123456780"));

        mockMvc.perform(put("/addressbook/update/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "firstName": "Amit",
                                    "lastName": "Kumar",
                                    "phoneNumber": "9123456780"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Amit"))
                .andExpect(jsonPath("$.lastName").value("Kumar"));

        verify(addressBookService).updateContact(eq(1), any(AddressBookDTO.class));
    }

    // Test PUT with missing ID returns 404
    @Test
    void shouldReturn404WhenUpdatingMissingContact() throws Exception {

        when(addressBookService.updateContact(
                eq(100), any(AddressBookDTO.class))).thenReturn(null);

        mockMvc.perform(put("/addressbook/update/100")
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

        when(addressBookService.deleteContact(1)).thenReturn(true);

        mockMvc.perform(delete("/addressbook/delete/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Contact deleted successfully with ID: 1"));

        verify(addressBookService).deleteContact(1);
    }

    // Test DELETE with missing ID returns 404
    @Test
    void shouldReturn404WhenDeletingMissingContact() throws Exception {

        when(addressBookService.deleteContact(999)).thenReturn(false);

        mockMvc.perform(delete("/addressbook/delete/999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Contact not found with ID: 999"));
    }
}
