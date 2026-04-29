import java.sql.*;

public class ProductDAO {
    // Adds a product to the MySQL table
    public void addProduct(int id, String name, int qty, double price) {
        String sql = "INSERT INTO products (id, name, quantity, price) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setInt(3, qty);
            pstmt.setDouble(4, price);
            
            pstmt.executeUpdate();
            System.out.println("✅ Product saved to database!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Retrieves and prints all products
    public void viewProducts() {
        String sql = "SELECT * FROM products";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            System.out.println("\n--- Product List ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + 
                                   " | Name: " + rs.getString("name") + 
                                   " | Qty: " + rs.getInt("quantity") + 
                                   " | Price: " + rs.getDouble("price"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}