package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Product management system using SQLite and JDBC.
 */
public class SQLiteDbExample {
	// // Define the database connection
	private static final String URL = "jdbc:sqlite:products.db";

	public static void main(String[] args) {
		try (Connection conn = DriverManager.getConnection(URL)) {
			if (conn != null) {
				System.out.println("Connected to SQLite database.");

				// 1. Create Table
				createTable(conn);

				// 2. Insert Data
				insertProduct(conn, "Laptop", 1200.50, 10);
				insertProduct(conn, "Smartphone", 800.00, 25);
				insertProduct(conn, "Headphones", 150.75, 50);

				// 3. Show Results
				selectAllProducts(conn);
			}
		} catch (SQLException e) {
			System.err.println("Database error: " + e.getMessage());
		}
	}

	/**
	 * Creates the Product table if it does not already exist.
	 */
	private static void createTable(Connection conn) throws SQLException {
		String sql = "CREATE TABLE IF NOT EXISTS Product ("
				+ "id INTEGER PRIMARY KEY AUTOINCREMENT,"
				+ "name TEXT NOT NULL,"
				+ "price REAL NOT NULL,"
				+ "quantity INTEGER NOT NULL"
				+ ");";
		try (Statement stmt = conn.createStatement()) {
			stmt.execute(sql);
			System.out.println("Table 'Product' is ready.");
		}
	}

	/**
	 * Inserts a new product record using PreparedStatement for security.
	 */
	private static void insertProduct(Connection conn, String name, double price, int qty) throws SQLException {
		String sql = "INSERT INTO Product(name, price, quantity) VALUES(?,?,?)";
		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, name);
			pstmt.setDouble(2, price);
			pstmt.setInt(3, qty);
			pstmt.executeUpdate();
			System.out.println("Inserted: " + name);
		}
	}

	private static void selectAllProducts(Connection conn) throws SQLException {
		String sql = "SELECT * FROM Product";
		System.out.println("\n--- Product List ---");
		try (Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {
			while (rs.next()) {
				System.out.println(
						rs.getInt("id") + "\t" +
								rs.getString("name") + "\t" +
								"$" + rs.getDouble("price") + "\t" +
								"Qty: " + rs.getInt("quantity"));
			}
		}
	}
}
