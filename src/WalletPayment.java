public class WalletPayment implements PaymentMethod {
    @Override
    public boolean pay(Customer customer, double amount) {
        if (customer.getServiceWalletAmount() >= amount) {
            customer.setServiceWalletAmount(customer.getServiceWalletAmount() - amount);
            return true;
        }
        return false;
    }
}
