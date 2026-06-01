package E_commerceBasedSystem;

public class Order {
    private int orderId;
    private String product;
    private int quantities;

    public Order(int orderId, String product, int quantities) {
        this.orderId = orderId;
        this.product = product;
        this.quantities = quantities;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public int getQuantities() {
        return quantities;
    }

    public void setQuantities(int quantities) {
        this.quantities = quantities;
    }


    public void add(Order order ) {
    }
}
