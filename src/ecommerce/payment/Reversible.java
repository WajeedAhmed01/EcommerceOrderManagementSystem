package ecommerce.payment;

public interface Reversible {

    default void process() {

        System.out.println("Processing payment reversal...");
    }

    void reverse();
}