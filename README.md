# Hibernate_DB_connectivity

A Java project demonstrating the fundamentals of Hibernate ORM with MySQL. This project covers Hibernate configuration, CRUD operations, HQL (Hibernate Query Language), and entity relationships using Maven.

---

## 🚀 Features

- Hibernate configuration using `hibernate.cfg.xml`
- CRUD Operations
  - Create
  - Read
  - Update
  - Delete
- HQL (Hibernate Query Language)
- Many-to-One Mapping (`Student` → `Department`)
- MySQL Database Integration
- Maven Project Structure

---

## 🛠️ Technologies Used

- Java
- Hibernate ORM 7
- MySQL
- Maven
- IntelliJ IDEA

---

## 📂 Project Structure

```
StudentDBcon
│
├── src
│   ├── main
│   │   ├── java/com/example
│   │   │   ├── App.java
│   │   │   ├── Student.java
│   │   │   └── Dept.java
│   │   └── resources
│   │       └── hibernate.cfg.xml
│   │
│   └── test
│
├── pom.xml
└── README.md
```

---

## 📌 Implemented Concepts

### Hibernate Configuration

- SessionFactory
- Session
- Transaction Management

### CRUD Operations

- Insert Records
- Fetch Records
- Update Records
- Delete Records

### HQL

Examples include:

- Fetch all students
- Parameterized queries

### Entity Relationship

Implemented **Many-to-One** relationship between:

- Student
- Department


## 📖 Learning Outcomes

Through this project, I learned:

- Hibernate ORM fundamentals
- Hibernate configuration
- Session and Transaction management
- CRUD operations
- HQL
- Entity Relationships
- Maven project management
- MySQL integration

---

## 📜 License

This project is created for learning and educational purposes.
