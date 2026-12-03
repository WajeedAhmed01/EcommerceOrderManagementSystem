package ecommerce.seller;

import java.util.List;

public class Seller {

    private int sellerId;
    private String sellerName;
    private List<Product> products;

    public Seller(int sellerId, String sellerName,
                  List<Product> products) {

        this.sellerId = sellerId;
        this.sellerName = sellerName;
        this.products = products;
    }

    public void displayProducts() {

        System.out.println("Seller ID: " + sellerId);
        System.out.println("Seller Name: " + sellerName);

        System.out.println("Available Products:");

        for (Product product : products) {
            product.displayProduct();
            System.out.println("----------------");
        }
    }
}