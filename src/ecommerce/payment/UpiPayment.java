package ecommerce.payment;

public class UpiPayment extends OnlinePayment
        implements Refundable, Reversible {

    public UpiPayment(String transactionId, double amount) {

        super(transactionId, amount);

        System.out.println("UPI Payment Constructor Called");
    }

    @Override
    public void pay(double amount) {

        System.out.println("Payment Method: UPI");
        System.out.println("Transaction ID: " + getTransactionId());
        System.out.println("Payment Amount: " + amount);
        System.out.println("UPI Payment Successful!");
    }

    @Override
    public void refund() {

        System.out.println("UPI Refund Successful!");
    }

    @Override
    public void reverse() {

        System.out.println("UPI Payment Reversed!");
    }

    @Override
    public void process() {

        System.out.println("UPI Payment Process:");

        Refundable.super.process();

        Reversible.super.process();
    }
}