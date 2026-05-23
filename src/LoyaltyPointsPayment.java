public class LoyaltyPointsPayment implements PaymentMethod {
    private static final double POINT_VALUE_RON = 0.1;

    @Override
    public boolean pay(Customer customer, double amount) {
        double pointsNeeded = amount / POINT_VALUE_RON;
        if (customer.getLoyaltyPoints() >= pointsNeeded) {
            customer.setLoyaltyPoints(customer.getLoyaltyPoints() - pointsNeeded);
            return true;
        }
        return false;
    }
}
