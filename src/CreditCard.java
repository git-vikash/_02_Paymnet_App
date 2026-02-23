public class CreditCard implements iPayment{


    @Override
    public boolean pay(double amt) {
        System.out.println("Credit card payment going on..."+ amt);
        return true;
    }
}
