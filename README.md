# 📚 Library Management System (Command Line)

A **command-line based Library Management System** built using **Core Java, JDBC, MySQL**, and clean architectural patterns (**DAO / DTO / Service**). This project demonstrates end-to-end CRUD operations, transaction handling (issue/return books), and database interaction without any frameworks.

---

## 🚀 Features

* 📖 **Book Management**

  * Add, view, update, delete books
  * Track book availability

* 👤 **Member Management**

  * Register members
  * View and manage member details

* 🔄 **Transaction Management**

  * Issue books to members
  * Return books
  * Maintain issue/return history

* 🧱 **Clean Architecture**

  * DAO pattern for database access
  * DTOs for data transfer
  * Service layer for business logic

* 💻 **Command Line Interface**

  * Menu-driven interactive CLI
  * Input validation and error handling

---

## 🛠️ Tech Stack

| Layer        | Technology          |
| ------------ | ------------------- |
| Language     | Java (Core Java)    |
| Database     | MySQL               |
| DB Access    | JDBC                |
| Architecture | DAO + DTO + Service |
| Interface    | Command Line (CLI)  |

---

## 📂 Project Structure

```
an_java-main/
│
├── src/
│   ├── Main.java                 # Application entry point (CLI menu)
│   │
│   ├── dao/                       # Data Access Layer
│   │   ├── BookDAO.java
│   │   ├── BookDAOImpl.java
│   │   ├── MemberDAO.java
│   │   ├── MemberDAOImpl.java
│   │   ├── TransactionDAO.java
│   │   └── TransactionDAOImpl.java
│   │
│   ├── dto/                       # Data Transfer Objects
│   │   ├── BookDTO.java
│   │   ├── MemberDTO.java
│   │   └── TransactionDTO.java
│   │
│   ├── service/                   # Business Logic Layer
│   │   ├── BookService.java
│   │   ├── MemberService.java
│   │   └── TransactionService.java
│   │
│   └── util/
│       └── DBConnection.java      # JDBC connection utility
```

---

## 🧩 Database Design (MySQL)

Create a database named **`library_db`** and use the following schema:

### 📘 `books` table

```sql
CREATE TABLE books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100),
    author VARCHAR(100),
    available BOOLEAN
);
```

### 👤 `members` table

```sql
CREATE TABLE members (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100)
);
```

### 🔄 `transactions` table

```sql
CREATE TABLE transactions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    book_id INT,
    member_id INT,
    issue_date DATE,
    return_date DATE,
    FOREIGN KEY (book_id) REFERENCES books(id),
    FOREIGN KEY (member_id) REFERENCES members(id)
);
```

---

## ⚙️ Configuration

Update database credentials in:

```
src/util/DBConnection.java
```

```java
private static final String URL = "jdbc:mysql://localhost:3306/library_db";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_mysql_password";
```

Also ensure **MySQL Connector/J** is added to your classpath.

---

## ▶️ How to Run

1. Clone or download the project
2. Create the database and tables in MySQL
3. Update DB credentials in `DBConnection.java`
4. Compile the project:

   ```bash
   javac Main.java
   ```
5. Run the application:

   ```bash
   java Main
   ```

---

## 📌 Learning Outcomes

* Practical use of **JDBC with MySQL**
* Implementation of **DAO & DTO patterns**
* Separation of concerns in Java projects
* Building a real-world **CLI-based system**
* Handling transactions and database integrity

---

## 🔮 Future Enhancements

* Login & role-based access (Admin / User)
* Fine calculation for late returns
* Search & filter functionality
* File-based backup or export
* Migration to Spring Boot / Hibernate

---

## 👨‍💻 Author

**Surya**
Core Java | JDBC | SQL | Backend Fundamentals

---

## ⭐ Notes

This project is intentionally framework-free to strengthen **fundamentals**, making it ideal for:

* Academic submissions
* Placement preparation
* JDBC & Core Java practice

---

✅ *Clean. Practical. Interview-ready.*
