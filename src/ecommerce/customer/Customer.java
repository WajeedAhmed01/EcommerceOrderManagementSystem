package ecommerce.customer;

public class Customer {

    private int customerId;
    private String customerName;
    private Address address;

    public Customer(int customerId, String customerName, Address address) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.address = address;
    }

    public void displayCustomerDetails() {

        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);

        System.out.println("Customer Address:");

        address.displayAddress();
    }
}