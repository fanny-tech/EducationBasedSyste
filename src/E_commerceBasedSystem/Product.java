package E_commerceBasedSystem;

public class Product {
    private int id;
    private String name;
    private String stock;

    public Product(int id, String name, String stock) {
        this.id = id;
        this.name = name;
        this.stock = stock;

    }

    public static void put(int id, String orange) {
    }

    public static Product values(int productid) {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStock() {
        return stock;
    }

    public void setStock(String stock) {
        this.stock = stock;
    }
}
