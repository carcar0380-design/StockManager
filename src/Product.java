public class Product {

    private int id;
    private String name;
    private String category;
    private double price;
    private int stock;

    public Product(int id, String name, String category,
            double price, int stock) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void showInfo() {
        System.out.println(name + " | " + price + "€ | Stock: " + stock);
    }

    public void restock(int quantity) {
        stock += quantity;
    }

    public void sell(int quantity) {

        if (quantity > 0 && quantity <= stock) {
            stock -= quantity;
        } else {
            System.out.println("Venta no permitida");
        }
    }
}