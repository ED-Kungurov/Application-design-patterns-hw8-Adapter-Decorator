public class Main2 {
    public static void main(String[] args) {
        IPaymentProcessor Paypal = new PayPalPaymentProcessor();
        StripePaymentService Stripe = new StripePaymentService();
        IPaymentProcessor StripeAdapter = new StripePaymentAdapter(Stripe);
        Paypal.ProcessPayment(1000.212);
        StripeAdapter.ProcessPayment(1000.212);
    }
}
