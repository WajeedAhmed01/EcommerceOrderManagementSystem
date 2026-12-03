package ecommerce.payment;

public interface Refundable {

    default void process() {

        System.out.println("Processing refund...");
    }

    void refund();
}