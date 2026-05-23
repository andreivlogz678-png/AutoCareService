public class CardPayment implements PaymentMethod {
    private String cardLastFourDigits;

    public CardPayment(String cardLastFourDigits) {
        this.cardLastFourDigits = cardLastFourDigits;
    }

    public String getCardLastFourDigits() { return cardLastFourDigits; }
    public void setCardLastFourDigits(String cardLastFourDigits) { this.cardLastFourDigits = cardLastFourDigits; }

    @Override
    public boolean pay(Customer customer, double amount) {
        System.out.println("Processing card payment of " + amount + " RON using card ending in " + cardLastFourDigits + ".");
        return amount > 0;
    }
}
