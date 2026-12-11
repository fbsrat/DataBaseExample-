import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.*;
import java.math.BigDecimal;

public class DatabaseExample {

    public static void main(String[] args) {

        // Setup DataSource
        BasicDataSource dataSource = new BasicDataSource();

        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword("yearup2026");

        // Query the database
        String sql = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock FROM products";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // Display table headings
            System.out.printf("%-5s %-35s %10s %8s%n",
                    "Id", "Name", "Price", "Stock");

            System.out.println(
                    "-------------------------------------------------------------");

            // Retrieve all products
            while (rs.next()) {

                int id = rs.getInt("ProductID");
                String name = rs.getString("ProductName");
                BigDecimal price = rs.getBigDecimal("UnitPrice");
                int stock = rs.getInt("UnitsInStock");

                // Display product information
                System.out.printf("%-5d %-35s %10.2f %8d%n",
                        id, name, price, stock);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}