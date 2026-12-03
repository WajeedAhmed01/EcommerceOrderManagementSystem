package ecommerce.payment;

public abstract class OnlinePayment implements Payment {

    private String transactionId;
    private double amount;

    public OnlinePayment(String transactionId, double amount) {

        System.out.println("OnlinePayment Constructor Called");

        this.transactionId = transactionId;
        this.amount = amount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }
}