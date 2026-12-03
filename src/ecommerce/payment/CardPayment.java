package ecommerce.payment;

public class CardPayment extends OnlinePayment {

    public CardPayment(String transactionId, double amount) {

        super(transactionId, amount);

        System.out.println("Card Payment Constructor Called");
    }

    @Override
    public void pay(double amount) {

        System.out.println("Payment Method: Card");
        System.out.println("Transaction ID: " + getTransactionId());
        System.out.println("Payment Amount: " + amount);
        System.out.println("Card Payment Successful!");
    }
}