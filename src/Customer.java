import java.util.ArrayList;
import java.util.Objects;

public class Customer extends User {
    private Address address;
    private ArrayList<Vehicle> vehicles;
    private double loyaltyPoints;
    private double serviceWalletAmount;

    public Customer(String name, String phone, String username, String password, String email, Address address) {
        super(name, phone, username, password, email);
        this.address = address;
        this.vehicles = new ArrayList<>();
        this.loyaltyPoints = 0;
        this.serviceWalletAmount = 0;
    }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public ArrayList<Vehicle> getVehicles() { return vehicles; }

    public double getLoyaltyPoints() { return loyaltyPoints; }
    public void setLoyaltyPoints(double loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }

    public double getServiceWalletAmount() { return serviceWalletAmount; }
    public void setServiceWalletAmount(double serviceWalletAmount) { this.serviceWalletAmount = serviceWalletAmount; }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    @Override
    public void identify() {
        System.out.println("I am a customer who books car service appointments.");
    }

    @Override
    public void display() {
        System.out.println("----- CUSTOMER -----");
        System.out.println("Name: " + getName());
        System.out.println("Phone: " + getPhone());
        System.out.println("Address: " + address);
        System.out.println("Wallet: " + serviceWalletAmount);
        System.out.println("Loyalty points: " + loyaltyPoints);
        System.out.println("Vehicles:");
        for (Vehicle vehicle : vehicles) {
            System.out.println("\t- " + vehicle);
        }
    }

    @Override
    public String toString() {
        return String.format("Customer: %s | Phone: %s | Address: %s", getName(), getPhone(), address);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        if (!super.equals(o)) return false;
        Customer customer = (Customer) o;
        return Double.compare(customer.loyaltyPoints, loyaltyPoints) == 0 &&
                Double.compare(customer.serviceWalletAmount, serviceWalletAmount) == 0 &&
                Objects.equals(address, customer.address) &&
                Objects.equals(vehicles, customer.vehicles);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), address, vehicles, loyaltyPoints, serviceWalletAmount);
    }
}
