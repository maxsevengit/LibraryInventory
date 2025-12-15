# Library Book Inventory Management System

A console-based Java application for managing a library's book inventory with full CRUD (Create, Read, Update, Delete) operations.

## Features

✅ **Add Books** - Add new books with unique ID, title, author, price, and quantity  
✅ **View All Books** - Display complete inventory in a formatted table  
✅ **Update Books** - Modify price and/or quantity of existing books  
✅ **Delete Books** - Remove books from inventory with confirmation  
✅ **Search Books** - Find books by title (case-insensitive partial matching)  
✅ **Input Validation** - Ensures price and quantity are always positive

## Project Structure

```
LibraryInventory/
├── Book.java              # Book model with validation
├── LibraryInventory.java  # Service layer for inventory management
└── Main.java              # Console UI and application entry point
```

## How to Compile

```bash
javac LibraryInventory/*.java
```

## How to Run

```bash
java LibraryInventory.Main
```

## Usage Guide

### Main Menu Options

1. **Add New Book** - Enter book details (ID, title, author, price, quantity)
2. **View All Books** - See all books in a formatted table
3. **Update Book** - Modify price, quantity, or both for an existing book
4. **Delete Book** - Remove a book by ID (with confirmation)
5. **Search Book by Title** - Find books by partial title match
6. **Exit** - Close the application

### Validation Rules

- **Price**: Must be a positive number (> 0)
- **Quantity**: Must be a positive integer (> 0)
- **Book ID**: Must be unique across all books

### Example Usage

```
--- ADD NEW BOOK ---
Enter Book ID: B001
Enter Title: The Great Gatsby
Enter Author: F. Scott Fitzgerald
Enter Price: $15.99
Enter Quantity: 10

✓ Book added successfully!
```

## Class Descriptions

### Book.java
- Represents a single book entity
- Validates price and quantity in constructor and setters
- Provides formatted string output for display

### LibraryInventory.java
- Manages the collection of books using ArrayList
- Implements all CRUD operations
- Provides search functionality with case-insensitive matching

### Main.java
- Console-based user interface
- Interactive menu system
- Input validation and error handling
- Formatted output for better readability

## Error Handling

The application handles:
- Duplicate book IDs
- Invalid numeric inputs
- Negative or zero prices/quantities
- Non-existent book IDs during update/delete operations

## Technologies Used

- **Language**: Java
- **Collections**: ArrayList, Stream API
- **Input**: Scanner
- **Design Pattern**: Service Layer Pattern

---

**Author**: Library Inventory System  
**Version**: 1.0  
**Date**: December 2025
