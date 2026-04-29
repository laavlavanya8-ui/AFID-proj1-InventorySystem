
import java.sql.*;
import java.util.*;

public class ProductDAOImpl {

    Connection conn;

    public ProductDAOImpl() {
        try {
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/inventory_db",
                "root",
                "admin"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addProduct(Product p) {
        try {
            String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, p.id);
            ps.setString(2, p.name);
            ps.setInt(3, p.quantity);
            ps.setDouble(4, p.price);
            ps.setInt(5, p.reorderLevel);

            ps.executeUpdate();
            System.out.println("✅ Product Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();

        try {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM products");

            while (rs.next()) {
                list.add(new Product(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getInt(3),
                        rs.getDouble(4),
                        rs.getInt(5)
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}