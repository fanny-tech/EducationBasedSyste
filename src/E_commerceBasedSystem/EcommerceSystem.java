package E_commerceBasedSystem;

import java.util.ArrayList;
import java.util.HashMap;

public class EcommerceSystem {
    HashMap<Integer, Product> product = new HashMap<>();
    ArrayList<Order> orders = new ArrayList<>();
    String quantity;
    void addproduct(Product product) {
        Product.put(
                product.getId(),
                "orange");

        System.out.println(
                product.getName()
                        + " Added");
    }

    public void showProduct() {
        for (Product p : product.values()) {
            System.out.println(p.getId() + " " + p.getName() + " " + p.getStock());
        }
    }

    public void createOrder(int productid, int quantity, int orderid) {
        if (!product.containsKey(productid)) {
            System.out.println("product not found");
            return;
        }
        Product p = product.get(productid);
         if ( quantity > p.getStock()) {
            System.out.println("insufficient stock");
            return;
        }
        p.setStock(p.getStock() - quantity);
    }
}






