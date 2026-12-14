
@FunctionalInterface
interface Payment {

    // Abstract method
    void pay(double amount);

    // Default method
    default void paymentStatus() {
        System.out.println("Payment processing...");
    }

    // Static method
    static void paymentInfo() {
        System.out.println("Welcome to Payment Gateway");
    }
}

class PaymentPracticeInterfaces {

    public static void main(String[] args) {

        // Lambda implementation of abstract method
        Payment p = amount ->
            System.out.println("Payment successful: Rs." + amount);

        // Calling static method using interface name
        Payment.paymentInfo();

        // Calling default method using object
        p.paymentStatus();

        // Calling abstract method using object
        p.pay(5000);
    }
}
