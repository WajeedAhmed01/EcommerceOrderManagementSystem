package ecommerce.order;

import ecommerce.customer.Customer;
import ecommerce.seller.Product;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private int orderId;
    private Customer customer;
    private List<OrderItem> orderItems;

    public Order(int orderId, Customer customer) {

        this.orderId = orderId;
        this.customer = customer;
        this.orderItems = new ArrayList<>();
    }

    // Add products to the order
    public void addProduct(Product product, int quantity) {

        OrderItem item = new OrderItem(product, quantity);

        orderItems.add(item);
    }

    // Display order details
    public void displayOrderItems() {

        System.out.println("Order ID: " + orderId);

        System.out.println("Customer Details:");
        customer.displayCustomerDetails();

        System.out.println("\nOrder Items:");

        for (OrderItem item : orderItems) {

            item.displayOrderItem();

            System.out.println("----------------");
        }
    }

    // Calculate total order amount
    public double calculateTotalAmount() {

        double total = 0;

        for (OrderItem item : orderItems) {

            total += item.calculateItemTotal();
        }

        return total;
    }
}