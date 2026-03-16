# 📚 Library Book Borrowing System

A console-based library management system built with Java and PostgreSQL.

## 🛠 Tech Stack
- Java 25
- PostgreSQL 15
- Maven
- JDBC

## ✨ Features
- Add books to the library
- Register users
- Borrow books
- Return books
- View all available books

## 🗄 Database Schema
- `books` — stores book information
- `users` — stores user information  
- `borrowings` — tracks book borrowing history

## 🚀 Getting Started

### Prerequisites
- Java 25
- PostgreSQL 15
- Maven

### Setup
1. Clone the repository
   git clone https://github.com/wttglove/library-book-borrowing-system.git

2. Create the database
   psql postgres
   CREATE DATABASE library_db;

3. Run the schema
   psql library_db < schema.sql

4. Run the app
   mvn package -DskipTests
   java -cp "target/library-system-1.0-SNAPSHOT.jar:$HOME/.m2/repository/org/postgresql/postgresql/42.7.3/postgresql-42.7.3.jar" com.library.App

## 📁 Project Structure
src/
└── main/java/com/library/
    ├── App.java
    ├── Book.java
    ├── User.java
    ├── DatabaseConnection.java
    └── LibraryManager.java