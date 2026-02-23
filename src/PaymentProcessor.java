public class PaymentProcessor {
    private iPayment ipay;

    PaymentProcessor(iPayment ipay){  //constructor dependency injection
        this.ipay=ipay;
    }
    public void processPayment(double amt){
        boolean pay=ipay.pay(amt);
        if (pay)
            System.out.println("Payment done-- Thanks you!");
        else System.out.println("Payment failed.");
    }
}
