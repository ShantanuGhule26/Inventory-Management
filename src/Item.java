
public class Item {
    private int id;
    private String name;
    private String category;
    private int supplierId;
    private int stock;
    private double price;

    public Item(int id, String name, String category, int supplierId, int stock, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.supplierId = supplierId;
        this.stock = stock;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getSupplierId() { return supplierId; }
    public int getStock() { return stock; }
    public double getPrice() { return price; }
}
