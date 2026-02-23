public class SodexoCard implements iPayment{
    @Override
    public boolean pay(double amt) {
        System.out.println("Sodexo payment going on..."+amt);
        return true;
    }
}
