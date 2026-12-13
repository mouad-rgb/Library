# Library

A desktop application to manage the books of a library, written in Java with the MVC pattern.

## Features

- Add a book (title, author, year of publication)
- Show all books in a table
- Update a book by editing its row, then clicking **Update**
- Delete a book, with a confirmation
- Input checks: empty fields and non-numeric year
- Data saved in a MySQL database

## Screenshots

### Add a book
![Add a book](screenshots/add-book.png)

### List of books
![List of books](screenshots/book-list.png)

### Input validation
![Validation message](screenshots/validation.png)

### Delete confirmation
![Delete confirmation](screenshots/delete.png)

## Technologies

Java, Swing, JDBC, MySQL (XAMPP), MySQL Connector/J, Eclipse

## Project structure

| Package | Class | Role |
|---|---|---|
| `app` | `Main` | Starts the application |
| `model` | `Book` | Represents one book |
| `view` | `AddView`, `ShowView` | The two windows |
| `controller` | `LibraryController` | Handles button clicks |
| `dao` | `BookDAO` | Runs the SQL queries |
| `util` | `DBConnection` | Opens the MySQL connection |

## How to run

1. Start **MySQL** in XAMPP.
2. In phpMyAdmin, run `database.sql`.
3. Import the project into Eclipse (**File > Import > Existing Projects into Workspace**).
4. Check that `Driver/mysql-connector-j-26.10.0.jar` is in the Build Path.
5. Run `app/Main.java`.

The connection uses user `root` with an empty password (XAMPP default). Change it in `util/DBConnection.java` if needed.
