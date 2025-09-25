//  payment processor that simply 'processes' and returns success
public class Payment {
    // Simulate processing payment and always succeed for demo purposes
    public static boolean processPayment(double amount) {
        System.out.printf("Processing payment of %.2f...\n", amount);
        // In real app, connect to gateway here
        System.out.println("Payment successful (dummy).");
        return true;
    }
}
