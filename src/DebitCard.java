public class DebitCard implements iPayment {

    @Override
    public boolean pay(double amt) {
        System.out.println("Debit card payment going on..." + amt);
        return true;
    }
}
