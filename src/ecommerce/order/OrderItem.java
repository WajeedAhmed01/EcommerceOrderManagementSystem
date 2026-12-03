package ecommerce.order;

import ecommerce.seller.Product;

public class OrderItem {

    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {

        this.product = product;
        this.quantity = quantity;
    }

    public double calculateItemTotal() {

        return product.getPrice() * quantity;
    }

    public void displayOrderItem() {

        System.out.println("Product: " + product.getProductName());
        System.out.println("Price: " + product.getPrice());
        System.out.println("Quantity: " + quantity);
        System.out.println("Item Total: " + calculateItemTotal());
    }
}