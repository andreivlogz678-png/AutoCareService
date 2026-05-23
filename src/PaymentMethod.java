public interface PaymentMethod {
    boolean pay(Customer customer, double amount);
}
