import java.util.Objects;

public class Payment {
    private double amount;
    private boolean completed;
    private PaymentMethod method;

    public Payment(double amount, PaymentMethod method) {
        this.amount = amount;
        this.method = method;
        this.completed = false;
    }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public boolean isCompleted() { return completed; }

    public PaymentMethod getMethod() { return method; }
    public void setMethod(PaymentMethod method) { this.method = method; }

    public boolean complete(Customer customer) {
        completed = method.pay(customer, amount);
        return completed;
    }

    public void display() {
        System.out.println("----- PAYMENT -----");
        System.out.println("Amount: " + amount + " RON");
        System.out.println("Completed: " + completed);
        System.out.println("Method: " + method.getClass().getSimpleName());
    }

    @Override
    public String toString() {
        return String.format("Payment: %.2f RON | Completed: %b | Method: %s", amount, completed, method.getClass().getSimpleName());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Payment)) return false;
        Payment payment = (Payment) o;
        return Double.compare(payment.amount, amount) == 0 && completed == payment.completed;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, completed);
    }
}
