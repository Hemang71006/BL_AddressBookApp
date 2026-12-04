
package com.addressbook.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Address Book Application
 * Module       : DTO Testing
 * Author       : Hemang
 * Date         : 03-11-2026
 *
 * Description:
 * Tests the AddressBookDTO constructors, fields, and accessors.
 */
class AddressBookDTOTest {

    // Test default constructor initializes fields to null
    @Test
    void shouldCreateDtoWithDefaultConstructor() {

        AddressBookDTO dto = new AddressBookDTO();

        assertNull(dto.getFirstName());
        assertNull(dto.getLastName());
        assertNull(dto.getPhoneNumber());
    }

    // Test parameterized constructor sets all fields
    @Test
    void shouldCreateDtoWithParameterizedConstructor() {

        AddressBookDTO dto = new AddressBookDTO(
                "Hemang", "Sharma", "9876543210"
        );

        assertEquals("Hemang", dto.getFirstName());
        assertEquals("Sharma", dto.getLastName());
        assertEquals("9876543210", dto.getPhoneNumber());
    }

    // Test setters update every DTO field
    @Test
    void shouldUpdateDtoFieldsUsingSetters() {

        AddressBookDTO dto = new AddressBookDTO();

        dto.setFirstName("Rahul");
        dto.setLastName("Kumar");
        dto.setPhoneNumber("9123456780");

        assertEquals("Rahul", dto.getFirstName());
        assertEquals("Kumar", dto.getLastName());
        assertEquals("9123456780", dto.getPhoneNumber());
    }

    // Test phone number remains a String with leading zeros
    @Test
    void shouldPreservePhoneNumberWithLeadingZeros() {

        AddressBookDTO dto = new AddressBookDTO(
                "Amit", "Verma", "0987654321"
        );

        assertEquals("0987654321", dto.getPhoneNumber());
    }

    // Test null field values are accepted
    @Test
    void shouldAcceptNullFieldValues() {

        AddressBookDTO dto = new AddressBookDTO(null, null, null);

        assertNull(dto.getFirstName());
        assertNull(dto.getLastName());
        assertNull(dto.getPhoneNumber());
    }

    // Test empty string field values are accepted
    @Test
    void shouldAcceptEmptyStringFieldValues() {

        AddressBookDTO dto = new AddressBookDTO("", "", "");

        assertEquals("", dto.getFirstName());
        assertEquals("", dto.getLastName());
        assertEquals("", dto.getPhoneNumber());
    }

    // Test separate DTO instances do not share state
    @Test
    void shouldKeepSeparateDtosIndependent() {

        AddressBookDTO first = new AddressBookDTO(
                "Hemang", "Sharma", "9876543210"
        );
        AddressBookDTO second = new AddressBookDTO(
                "Rahul", "Kumar", "9123456780"
        );

        first.setLastName("Verma");

        assertEquals("Verma", first.getLastName());
        assertEquals("Kumar", second.getLastName());
    }
}
