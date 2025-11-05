public class PayPalPaymentProcessor implements IPaymentProcessor {
    @Override
    public void ProcessPayment(double amount) {
        System.out.println("Payment through Paypal amount is " + amount);
    }
}
