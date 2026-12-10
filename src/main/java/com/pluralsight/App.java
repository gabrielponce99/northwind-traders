package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword(System.getenv("DB_PASSWORD"));

        displayCategories(dataSource);

        Scanner scanner = new Scanner(System.in);

        int categoryId = askForCategoryId(scanner);

        displayProducts(dataSource, categoryId);
    }

    public static void displayProducts(BasicDataSource dataSource, int categoryId) {
        String sql = "SELECT ProductName, UnitPrice FROM products WHERE CategoryID = ? ORDER BY ProductName";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, categoryId);

            try (ResultSet resultSet = statement.executeQuery()) {
                boolean found = false;
                while (resultSet.next()) {
                    found = true;
                    String name = resultSet.getString("ProductName");
                    BigDecimal price = resultSet.getBigDecimal("UnitPrice");
                    System.out.printf("%s: $%.2f%n", name, price);
                }
                if (!found) {
                    System.out.println("No products found for category: " + categoryId);
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not load the products: " + e.getMessage());
        }
    }

    public static void displayCategories(BasicDataSource dataSource) {
        String sql = "SELECT CategoryID, CategoryName FROM categories ORDER BY CategoryID";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            System.out.println("------ Categories ------");
            System.out.println("------------------------");
            while (resultSet.next()) {
                int id = resultSet.getInt("CategoryID");
                String name = resultSet.getString("CategoryName");
                System.out.println(id + ") " + name);
            }
        } catch (SQLException e) {
            System.out.println("Could not load the categories: " + e.getMessage());
        }
    }

    public static int askForCategoryId(Scanner scanner) {
        while (true) {
            System.out.println("\nEnter a category id: ");
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("\"" + input + "\" is not a valid category id. Please enter a number like 1 or 12");
            }
        }
    }

    // First Testing to see if it displays all the products from northwind database

//        try (Connection connection = dataSource.getConnection();
//             PreparedStatement statement = connection.prepareStatement(sql);
//             ResultSet resultSet = statement.executeQuery()) {
//
//            while (resultSet.next()) {
//                String name = resultSet.getString("ProductName");
//                BigDecimal price = resultSet.getBigDecimal("UnitPrice");
//                System.out.printf("%s: $%.2f%n", name, price);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
}