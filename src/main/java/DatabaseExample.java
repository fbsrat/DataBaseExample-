import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.*;
import java.math.BigDecimal;
import java.util.Scanner;

public class DatabaseExample {

    public static void main(String[] args) {

        try (BasicDataSource dataSource = new BasicDataSource();
             Scanner scanner = new Scanner(System.in)) {
            // Setup DataSource
            dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
            dataSource.setUsername("root");
            dataSource.setPassword("yearup2026");

            // Home Screen Menu
            while (true) {

                System.out.println("\n===== NORTHWIND TRADERS =====");
                System.out.println("What do you want to do?");
                System.out.println("1) Display all products");
                System.out.println("2) Display all customers");
                System.out.println("0) Exit");
                System.out.print("Select an option: ");

                String choice = scanner.nextLine().trim();

                switch (choice) {

                    case "1":
                        displayProducts(dataSource);
                        break;

                    case "2":
                        displayCustomers(dataSource);
                        break;

                    case "0":
                        System.out.println("Goodbye!");
                        return;

                    default:
                        System.out.println("Invalid option. Try again.");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Display all products
    private static void displayProducts(BasicDataSource dataSource) {

        String sql = "SELECT ProductID, ProductName, " +
                "UnitPrice, UnitsInStock FROM products";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n===== ALL PRODUCTS =====");

            System.out.printf("%-5s %-40s %10s %8s%n",
                    "Id", "Name", "Price", "Stock");

            System.out.println("-".repeat(66));

            while (rs.next()) {

                int id = rs.getInt("ProductID");
                String name = rs.getString("ProductName");
                BigDecimal price = rs.getBigDecimal("UnitPrice");
                int stock = rs.getInt("UnitsInStock");

                System.out.printf("%-5d %-40s %10.2f %8d%n",
                        id, name, price, stock);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Display all customers
    private static void displayCustomers(BasicDataSource dataSource) {

        String sql = "SELECT ContactName, CompanyName, City, " +
                "Country, Phone FROM customers ORDER BY Country";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n===== ALL CUSTOMERS =====");

            System.out.printf("%-25s %-40s %-20s %-20s %-25s%n",
                    "Contact Name",
                    "Company Name",
                    "City",
                    "Country",
                    "Phone");

            System.out.println("-".repeat(134));

            while (rs.next()) {

                String contactName = rs.getString("ContactName");
                String companyName = rs.getString("CompanyName");
                String city = rs.getString("City");
                String country = rs.getString("Country");
                String phone = rs.getString("Phone");

                System.out.printf("%-25s %-40s %-20s %-20s %-25s%n",
                        contactName,
                        companyName,
                        city,
                        country,
                        phone);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}