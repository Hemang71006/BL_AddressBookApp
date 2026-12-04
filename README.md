# Address Book Application

## Overview

The Address Book Application is a Spring Boot REST API that manages contact information such as first name, last name, and phone number. It follows a layered architecture with Controller, Service, Model, and DTO components. Contact data is stored in memory using a Java `ArrayList` and supports full CRUD (Create, Read, Update, Delete) operations through REST endpoints.

## Technologies Used

- **Java:** 21
- **Spring Boot:** 4.1.2
- **Maven:** Build and dependency management
- **Spring Web MVC:** REST API development
- **JUnit:** Unit testing
- **Mockito:** Mocking dependencies during testing
- **MockMvc:** Controller/API testing
- **MySQL Connector:** Database connectivity dependency (in-memory CRUD is used in the current implementation)
- **Git and GitHub:** Version control

## Project Structure

```text
AddressBook/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── addressbook/
│   │   │           ├── AddressBookApplication.java
│   │   │           ├── controller/
│   │   │           │   └── AddressBookController.java
│   │   │           ├── dto/
│   │   │           │   └── AddressBookDTO.java
│   │   │           ├── model/
│   │   │           │   └── AddressBook.java
│   │   │           └── service/
│   │   │               ├── AddressBookService.java
│   │   │               └── AddressBookServiceImpl.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── addressbook/
│                   ├── AddressBookApplicationTests.java
│                   ├── controller/
│                   │   └── AddressBookControllerTest.java
│                   ├── dto/
│                   │   └── AddressBookDTOTest.java
│                   ├── model/
│                   │   └── AddressBookTest.java
│                   └── service/
│                       ├── AddressBookServiceTest.java
│                       └── AddressBookServiceImplTest.java
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Features

### Section 1 – Application Setup

**UC1 – Spring Boot Project Setup**
- Created Spring Boot project with Maven (done in `develop` branch)
- Configured project structure and application properties
- Verified application startup

**UC2 – REST Controller**
- Created `AddressBookController` with `@RestController`
- Implemented HTTP endpoints for all CRUD operations
- Tested endpoints using MockMvc

### Section 2 – Address Book Development

**UC1 – DTO and Model**
- Created `AddressBookDTO` for transferring contact data
- Created `AddressBook` model representing a contact entity
- Fields: ID, First Name, Last Name, Phone Number

**UC2 – Service Layer**
- Created `AddressBookService` interface defining contact operations
- Created `AddressBookServiceImpl` with `@Service` annotation
- Implemented business logic separately from controller
- Used constructor-based dependency injection in controller
- Controller delegates all operations to the service layer

**UC3 – In-Memory CRUD Using ArrayList**
- Implemented contact management using Java `ArrayList`
- Contacts are stored in memory and reset when the application restarts

Operations:

- **Create:** Add a new contact with a unique auto-generated ID
- **Read:** Retrieve all contacts or a specific contact by ID
- **Update:** Modify existing contact details by ID
- **Delete:** Remove a contact by ID

## Application Architecture

```text
              Client
                |
                | HTTP Request
                v
        AddressBookController
                |
                | Method Call
                v
         AddressBookService
                |
                v
    AddressBookServiceImpl
                |
                | CRUD Operations
                v
           ArrayList
                |
                v
           Contact Data
```

### Component Responsibilities

| Component | Responsibility |
|---|---|
| Controller | Handles incoming HTTP requests and returns responses |
| DTO | Transfers contact data between application layers |
| Model | Represents the Address Book contact entity |
| Service | Defines business operation contracts |
| Service Implementation | Implements CRUD business logic and manages the ArrayList |

## REST API Endpoints

Base URL:

```text
http://localhost:8080
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/addressbook/hello` | Welcome message |
| GET | `/addressbook` | Retrieve all contacts |
| GET | `/addressbook/{id}` | Retrieve a contact by ID |
| POST | `/addressbook/create` | Create a new contact |
| PUT | `/addressbook/update/{id}` | Update an existing contact |
| DELETE | `/addressbook/delete/{id}` | Delete a contact |

### Sample JSON Request

```json
{
  "firstName": "Hemang",
  "lastName": "Sharma",
  "phoneNumber": "9876543210"
}
```

### Sample API Responses

**Create Contact – POST**

```json
{
  "id": 1,
  "firstName": "Hemang",
  "lastName": "Sharma",
  "phoneNumber": "9876543210"
}
```

**Retrieve All Contacts – GET**

```json
[
  {
    "id": 1,
    "firstName": "Hemang",
    "lastName": "Sharma",
    "phoneNumber": "9876543210"
  }
]
```

**Delete Contact – DELETE**

```text
Contact deleted successfully with ID: 1
```

## How to Run the Project

### Prerequisites

- Java Development Kit (JDK) 21
- Git
- IntelliJ IDEA or another Java IDE

### Step 1 – Clone the Repository

```bash
git clone https://github.com/Hemang71006/BL_AddressBookApp.git
```

### Step 2 – Navigate to the Project

```bash
cd BL_AddressBookApp
```

### Step 3 – Verify Java Installation

```bash
java -version
```

### Step 4 – Build the Project

On Windows PowerShell:

```powershell
.\mvnw.cmd clean install
```

### Step 5 – Run the Application

```powershell
.\mvnw.cmd spring-boot:run
```

The application starts at:

```text
http://localhost:8080
```

## Testing

Run all tests:

```powershell
.\mvnw.cmd clean test
```

Tests cover:

**Service Layer Tests**
- Retrieve all contacts
- Retrieve contact by ID
- Handle invalid contact IDs
- Create contacts
- Generate unique contact IDs
- Update existing contacts
- Handle updates for invalid IDs
- Delete existing contacts
- Handle deletion of invalid IDs

**Controller Layer Tests**
- Verify welcome endpoint
- Test GET all contacts
- Test GET contact by ID
- Test invalid contact ID response
- Test POST contact creation
- Test PUT contact update
- Test invalid update response
- Test DELETE contact
- Test invalid deletion response

## Git Workflow

The project uses `develop` as the integration branch. Each feature is developed in its own feature branch, tested, and merged into `develop` once.

| Branch | Purpose |
|---|---|
| `main` | Stable project branch |
| `develop` | Integration branch |
| `feature/section1-uc2-rest-controller` | Section 1 – UC2 – REST Controller |
| `feature/section2-uc1-dto-model` | Section 2 – UC1 – DTO and Model |
| `feature/section2-uc2-service-layer` | Section 2 – UC2 – Service Layer |
| `feature/section2-uc3-in-memory-crud` | Section 2 – UC3 – In-Memory CRUD |

Project setup (Section 1 – UC1) is part of `develop`.

## Current Limitations

- Contact records are stored in an in-memory `ArrayList`
- Data is not permanently stored
- Restarting the application clears the contact list
- MySQL connectivity is configured as a dependency, but database-backed CRUD persistence is not part of the current implementation

## Future Scope

- Integrating MySQL for permanent data storage
- Adding input validation
- Implementing exception handling
- Adding search and sorting capabilities
- Adding support for multiple address books

## Author

**Hemang**

## Repository

[GitHub – BL_AddressBookApp](https://github.com/Hemang71006/BL_AddressBookApp)
