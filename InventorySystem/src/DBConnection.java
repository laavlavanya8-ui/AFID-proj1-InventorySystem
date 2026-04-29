
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            // Adjust "admin" to "" if you are using XAMPP without a password
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/inventory_db", "root", "admin"
            );
        } catch (Exception e) {
            System.out.println("❌ Database Connection Error!");
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {
        if (getConnection() != null) {
            System.out.println("✅ Connected Successfully!");
        }
    }
}