public class PaymentProcessing1 {
    public static void main(String[] args) {
        try {
            // Simulate payment failure
            throw new Exception("Payment failed");
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            System.out.println("Cleanup done");
        }

        System.out.println("C-DAC Mumbai");
    }
}
