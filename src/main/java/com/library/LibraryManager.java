package com.library;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LibraryManager {
    private Connection conn;

    public LibraryManager (Connection conn) {
        this.conn = conn;
    }

    public void addBook (String title, String author) throws Exception {
        PreparedStatement stmt = conn.prepareStatement("INSERT INTO books (title, author) VALUES (?, ?)");
        stmt.setString(1, title); 
        stmt.setString(2, author); 
        stmt.executeUpdate();
    }

    public void addUser (String username) throws Exception {
        PreparedStatement stmt = conn.prepareStatement("INSERT INTO users (username) VALUES (?)");
        stmt.setString(1, username);
        stmt.executeUpdate();
    }

    public void getAllBooks () throws Exception {
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM books");
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " + rs.getString("title"));
        }   
    }

    public void borrowBook (int bookId, int userId) throws Exception {
        PreparedStatement stmt = conn.prepareStatement("UPDATE books SET is_available = ? WHERE id = ?");
        stmt.setBoolean(1, false);
        stmt.setInt(2, bookId);
        stmt.executeUpdate();
        PreparedStatement stmt2 = conn.prepareStatement("INSERT INTO borrowings (book_id, user_id) VALUES (?, ?)");
        stmt2.setInt(1, bookId);
        stmt2.setInt(2, userId);
        stmt2.executeUpdate();
    }

    public void returnBook (int bookId) throws Exception {
        PreparedStatement stmt = conn.prepareStatement("UPDATE books SET is_available = ? WHERE id = ?");
        stmt.setBoolean(1, true);
        stmt.setInt(2, bookId);
        stmt.executeUpdate();

        // 2. Оновити borrowings
        PreparedStatement stmt2 = conn.prepareStatement("UPDATE borrowings SET return_date = NOW() WHERE book_id = ? AND return_date IS NULL");
        stmt2.setInt(1, bookId);
        stmt2.executeUpdate();
    }
}

