import java.util.Objects;

public class ServicePart {
    private String name;
    private double price;
    private boolean originalPart;

    public ServicePart(String name, double price) {
        this(name, price, true);
    }

    public ServicePart(String name, double price, boolean originalPart) {
        this.name = name;
        this.price = price;
        this.originalPart = originalPart;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public boolean isOriginalPart() { return originalPart; }
    public void setOriginalPart(boolean originalPart) { this.originalPart = originalPart; }

    public void display() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return String.format("%s - %.2f RON - %s", name, price, originalPart ? "OEM" : "aftermarket");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ServicePart)) return false;
        ServicePart that = (ServicePart) o;
        return Double.compare(that.price, price) == 0 &&
                originalPart == that.originalPart &&
                Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, originalPart);
    }
}
