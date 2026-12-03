package ecommerce;

import java.util.Arrays;
import java.util.List;

import ecommerce.customer.Address;
import ecommerce.customer.Customer;
import ecommerce.seller.Product;
import ecommerce.seller.Seller;
import ecommerce.order.Order;
import ecommerce.payment.Payment;
import ecommerce.payment.UpiPayment;
import ecommerce.payment.CardPayment;

public class Main {

    public static void main(String[] args) {

        // 1. Create Address
        Address address = new Address(
                101,
                "MG Road",
                "Bangalore",
                560001
        );

        // 2. Create Customer
        Customer customer = new Customer(
                1,
                "Wajeed",
                address
        );

        System.out.println("========== CUSTOMER DETAILS ==========");
        customer.displayCustomerDetails();


        // 3. Create Products
        Product product1 = new Product(101, "Laptop", 55000);
        Product product2 = new Product(102, "Mouse", 800);
        Product product3 = new Product(103, "Keyboard", 1500);


        // 4. Create Seller
        List<Product> products = Arrays.asList(
                product1,
                product2,
                product3
        );

        Seller seller = new Seller(
                1,
                "Tech Store",
                products
        );

        System.out.println("\n========== SELLER PRODUCTS ==========");
        seller.displayProducts();


        // 5. Create Order
        Order order = new Order(1001, customer);

        // Add two products to the order
        order.addProduct(product1, 1);
        order.addProduct(product2, 2);

        System.out.println("\n========== ORDER DETAILS ==========");
        order.displayOrderItems();


        // 6. Calculate Order Total
        double totalAmount = order.calculateTotalAmount();

        System.out.println("\nTotal Order Amount: " + totalAmount);


        // 7. UPI Payment
        System.out.println("\n========== UPI PAYMENT ==========");

        Payment upiPayment = new UpiPayment(
                "UPI1001",
                totalAmount
        );

        processPayment(upiPayment, totalAmount);


        // 8. Refund and Reversal
        System.out.println("\n========== REFUND AND REVERSAL ==========");

        UpiPayment upi = (UpiPayment) upiPayment;

        upi.process();
        upi.refund();
        upi.reverse();


        // 9. Card Payment
        System.out.println("\n========== CARD PAYMENT ==========");

        Payment cardPayment = new CardPayment(
                "CARD1001",
                totalAmount
        );

        processPayment(cardPayment, totalAmount);
    }


    // Common payment processing method
    public static void processPayment(Payment payment, double amount) {

        payment.pay(amount);
    }
}