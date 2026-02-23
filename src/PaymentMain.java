public class PaymentMain {
    public static void main(String[] args) {
        iPayment creditPay=new CreditCard();
        iPayment debitPay=new DebitCard();
        iPayment sodexPay=new SodexoCard();  // manual injection of dependency

        PaymentProcessor pp=new PaymentProcessor(sodexPay);
        pp.processPayment(101);

    }
}
