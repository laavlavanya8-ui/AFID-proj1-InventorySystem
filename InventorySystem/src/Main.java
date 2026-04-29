import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Using ProductDAOImpl as seen in your file tabs
        ProductDAOImpl dao = new ProductDAOImpl(); 

        while (true) {
            System.out.println("\n1. Add Product");
            System.out.println("2. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine(); // Clear buffer

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Quantity: ");
                int qty = sc.nextInt();

                System.out.print("Price: ");
                double price = sc.nextDouble();

                System.out.print("Reorder Level: ");
                int reorder = sc.nextInt();
                sc.nextLine(); // Clear buffer

                // FIXED LINE 31: Now passes all 5 required values
                Product p = new Product(id, name, qty, price, reorder);
                dao.addProduct(p); 
                
                System.out.println("✅ Product process completed!");

            } else if (choice == 2) {
                break;
            }
        }
        sc.close();
    }
}