public class StripePaymentAdapter implements IPaymentProcessor{
    StripePaymentService processor;
    public StripePaymentAdapter(StripePaymentService processor) {
        this.processor = processor;
    }
    @Override
    public void ProcessPayment(double amount) {
        processor.MakeTransaction(amount);
    }
}
