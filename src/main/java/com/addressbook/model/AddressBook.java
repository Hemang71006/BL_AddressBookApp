
package com.addressbook.model;

/**
 * Project Name : Address Book Application
 * Module       : Address Book Model
 * Author       : Hemang
 * Date         : 03-11-2026
 *
 * Description:
 * Represents a contact in the Address Book application.
 */
public class AddressBook {

    private int id;
    private String firstName;
    private String lastName;
    private String phoneNumber;

    // Default constructor
    public AddressBook() {
    }

    // Parameterized constructor
    public AddressBook(int id, String firstName, String lastName, String phoneNumber) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
    }

    // Getter for id
    public int getId() {
        return id;
    }

    // Setter for id
    public void setId(int id) {
        this.id = id;
    }

    // Getter for firstName
    public String getFirstName() {
        return firstName;
    }

    // Setter for firstName
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Getter for lastName
    public String getLastName() {
        return lastName;
    }

    // Setter for lastName
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Getter for phoneNumber
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Setter for phoneNumber
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
