package ecommerce.customer;

public class Address {

    private int houseNumber;
    private String street;
    private String city;
    private int pincode;

    public Address(int houseNumber, String street,
                   String city, int pincode) {

        this.houseNumber = houseNumber;
        this.street = street;
        this.city = city;
        this.pincode = pincode;
    }

    public void displayAddress() {

        System.out.println("House Number: " + houseNumber);
        System.out.println("Street: " + street);
        System.out.println("City: " + city);
        System.out.println("Pincode: " + pincode);
    }
}