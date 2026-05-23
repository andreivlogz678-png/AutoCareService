import java.util.ArrayList;
import java.util.Objects;

public class ServiceTask {
    private String name;
    private double laborPrice;
    private int estimatedMinutes;
    private ArrayList<ServicePart> parts;

    public ServiceTask(String name, double laborPrice, int estimatedMinutes, ArrayList<ServicePart> parts) {
        this.name = name;
        this.laborPrice = laborPrice;
        this.estimatedMinutes = estimatedMinutes;
        this.parts = parts;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getLaborPrice() { return laborPrice; }
    public void setLaborPrice(double laborPrice) { this.laborPrice = laborPrice; }

    public int getEstimatedMinutes() { return estimatedMinutes; }
    public void setEstimatedMinutes(int estimatedMinutes) { this.estimatedMinutes = estimatedMinutes; }

    public ArrayList<ServicePart> getParts() { return parts; }

    public double getTotalPrice() {
        double total = laborPrice;
        for (ServicePart part : parts) {
            total += part.getPrice();
        }
        return total;
    }

    public void display() {
        System.out.println("Service: " + name + " | Labor: " + laborPrice + " RON | Duration: " + estimatedMinutes + " min");
        System.out.println("Parts:");
        for (ServicePart part : parts) {
            System.out.println("\t- " + part);
        }
        System.out.println("Total service price: " + getTotalPrice() + " RON");
    }

    @Override
    public String toString() {
        return String.format("%s (%.2f RON, %d min)", name, getTotalPrice(), estimatedMinutes);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ServiceTask)) return false;
        ServiceTask that = (ServiceTask) o;
        return Double.compare(that.laborPrice, laborPrice) == 0 &&
                estimatedMinutes == that.estimatedMinutes &&
                Objects.equals(name, that.name) &&
                Objects.equals(parts, that.parts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, laborPrice, estimatedMinutes, parts);
    }
}
