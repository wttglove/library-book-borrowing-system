package com.library;

import java.sql.Connection;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        System.out.println("Connected to PostgreSQL!");
        

        Scanner scanner = new Scanner(System.in);
        LibraryManager manager = new LibraryManager(conn);
        int choice;

        do {
            System.out.println("\n1. Add book");
            System.out.println("\n2. Add User");
            System.out.println("\n3. Show all books");
            System.out.println("\n4. Borrow book");
            System.out.println("\n5. Return book");
            System.out.println("\n0. Exit");
         
            choice = scanner.nextInt();

            switch (choice) {
                case 1: {
                    System.out.println("Title: ");
                    String title = scanner.next();
                    System.out.println("Author: ");
                    String author = scanner.next();
                    manager.addBook(title, author);
                    break;
                }
                case 2: {
                    System.out.println("Username: ");
                    String username = scanner.next();
                    manager.addUser(username);
                    break;
                }
                case 3: {
                    manager.getAllBooks();
                    break;
                }
                case 4: {
                    System.out.println("Book ID: ");
                    int bookId = scanner.nextInt();
                    System.out.println("User ID: ");
                    int userId = scanner.nextInt();
                    manager.borrowBook(bookId, userId);
                    break;
                }
                case 5: {
                    System.out.println("Book ID: ");
                    int bookId = scanner.nextInt();
                    manager.returnBook(bookId);
                    break;
                }
            
                case 0:
                    conn.close();
                    System.out.println("Goodbye!!!");
                    break;
            }
        } while (choice != 0);
    }
}
