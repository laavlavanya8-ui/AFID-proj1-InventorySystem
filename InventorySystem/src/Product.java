public class Product {

    int id;
    String name;
    int quantity;
    double price;
    int reorderLevel;

    public Product(int id, String name, int quantity, double price, int reorderLevel) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.reorderLevel = reorderLevel;
    }
}