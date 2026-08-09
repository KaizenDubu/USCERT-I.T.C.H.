# USCERT I.T.C.H.

**Inventory Tracking and Checking Hub**

USCERT I.T.C.H. is a desktop-based inventory management system developed for the University of San Carlos Emergency Response Team (USCERT). It was designed to replace manual equipment tracking with a centralized digital system for managing inventory, personnel, and equipment borrowing and returns.

## Features

- Secure user authentication
- Equipment inventory management
- Add, update, and remove equipment records
- Personnel management
- Equipment borrowing and return tracking
- Automatic inventory quantity updates
- Prevention of borrowing unavailable equipment
- Real-time table updates
- Input validation and error handling
- Local database operation

## Tech Stack

- **Java**
- **JavaFX**
- **MySQL**
- **JDBC**
- **Scene Builder**
- **XAMPP**
- **Git**

## System Overview

The application consists of three primary management modules:

### Inventory Management
Allows authorized users to view, add, edit, and remove equipment records while keeping track of available quantities.

### People Management
Stores and manages personnel information associated with equipment borrowing transactions.

### Lending Management
Records equipment borrowing and returning transactions. Inventory quantities are automatically adjusted whenever equipment is borrowed or returned.

## Architecture

The system follows an object-oriented and modular structure with components responsible for specific application functions, including:

- `InventoryController`
- `PeopleController`
- `LendController`
- `DatabaseManager`

JavaFX provides the desktop user interface, while JDBC handles communication between the Java application and the local MySQL database.

## Requirements

To run the project locally, you will need:

- Java / JDK
- JavaFX
- MySQL
- XAMPP
- JDBC MySQL Driver

The application is designed to operate locally and does not require an internet connection.

## Purpose

The project was developed to improve the accuracy and efficiency of USCERT's equipment management process by providing a structured system for inventory monitoring and lending records.

## Contributors

- **Raezan Cabang**
- **Adrian Jose L. Cortidor**
- **Kirk Louie N. Postrero**

## Academic Project

Developed at the **University of San Carlos** as part of a Computer Engineering software development project.
