import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Appointment {
    private Customer customer;
    private Vehicle vehicle;
    private ServiceCenter serviceCenter;
    private Mechanic mechanic;
    private ArrayList<ServiceTask> selectedServices;
    private LocalDate date;
    private AppointmentStatus status;
    private Payment payment;

    public Appointment(Customer customer, Vehicle vehicle, ServiceCenter serviceCenter,
                       Mechanic mechanic, ArrayList<ServiceTask> selectedServices, LocalDate date) {
        this.customer = customer;
        this.vehicle = vehicle;
        this.serviceCenter = serviceCenter;
        this.mechanic = mechanic;
        this.selectedServices = selectedServices;
        this.date = date;
        this.status = AppointmentStatus.CREATED;
    }

    public double calculateTotalAmount() {
        double total = 0;
        for (ServiceTask service : selectedServices) {
            total += service.getTotalPrice();
        }
        return total;
    }

    public int calculateEstimatedMinutes() {
        int totalMinutes = 0;
        for (ServiceTask service : selectedServices) {
            totalMinutes += service.getEstimatedMinutes();
        }
        return totalMinutes;
    }

    public void confirm() {
        status = AppointmentStatus.CONFIRMED;
    }

    public boolean completePayment(PaymentMethod paymentMethod) {
        payment = new Payment(calculateTotalAmount(), paymentMethod);
        boolean success = payment.complete(customer);
        if (success) {
            status = AppointmentStatus.COMPLETED;
            customer.setLoyaltyPoints(customer.getLoyaltyPoints() + calculateTotalAmount() * 0.05);
        }
        return success;
    }

    public Set<ServicePart> getAllRequiredParts() {
        Set<ServicePart> parts = new HashSet<>();
        for (ServiceTask service : selectedServices) {
            parts.addAll(service.getParts());
        }
        return parts;
    }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }

    public ServiceCenter getServiceCenter() { return serviceCenter; }
    public void setServiceCenter(ServiceCenter serviceCenter) { this.serviceCenter = serviceCenter; }

    public Mechanic getMechanic() { return mechanic; }
    public void setMechanic(Mechanic mechanic) { this.mechanic = mechanic; }

    public ArrayList<ServiceTask> getSelectedServices() { return selectedServices; }
    public void setSelectedServices(ArrayList<ServiceTask> selectedServices) { this.selectedServices = selectedServices; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public AppointmentStatus getStatus() { return status; }
    public Payment getPayment() { return payment; }

    public void display() {
        System.out.println("===== APPOINTMENT =====");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Vehicle: " + vehicle);
        System.out.println("Service center: " + serviceCenter.getName());
        System.out.println("Mechanic: " + mechanic.getName());
        System.out.println("Date: " + date);
        System.out.println("Status: " + status);
        System.out.println("Selected services:");
        for (ServiceTask service : selectedServices) {
            System.out.println("\t- " + service);
        }
        System.out.println("Estimated duration: " + calculateEstimatedMinutes() + " minutes");
        System.out.println("Total: " + calculateTotalAmount() + " RON");
        if (payment != null) {
            payment.display();
        }
    }

    @Override
    public String toString() {
        return String.format("Appointment for %s with %s on %s | Total %.2f RON | Status %s",
                customer.getName(), mechanic.getName(), date, calculateTotalAmount(), status);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Appointment)) return false;
        Appointment that = (Appointment) o;
        return Objects.equals(customer, that.customer) &&
                Objects.equals(vehicle, that.vehicle) &&
                Objects.equals(serviceCenter, that.serviceCenter) &&
                Objects.equals(mechanic, that.mechanic) &&
                Objects.equals(selectedServices, that.selectedServices) &&
                Objects.equals(date, that.date) &&
                status == that.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(customer, vehicle, serviceCenter, mechanic, selectedServices, date, status);
    }
}
