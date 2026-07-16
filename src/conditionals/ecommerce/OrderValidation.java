package conditionals.ecommerce;

public class OrderValidation {
    public static void main(String[] args) {
        boolean customerActive = true;
        double orderValue = 30;

        if (!customerActive) {
            System.out.println("Order rejected: inactive customer.");
        } else if (orderValue <= 0) {
            System.out.println("Order rejected: invalid order amount.");
        } else if (orderValue < 50) {
            System.out.println("Order rejected: minimum order amount not reached.");
        } else if (orderValue >= 500) {
            System.out.println("Order approved with free shipping.");
        } else {
            System.out.println("Order approved with standard shipping.");
        }
    }
}
