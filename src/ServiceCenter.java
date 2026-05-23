import java.util.ArrayList;
import java.util.Objects;

public class ServiceCenter {
    private String name;
    private Address address;
    private ServiceMenu serviceMenu;
    private TimeInterval schedule;
    private ArrayList<Mechanic> mechanics;

    public ServiceCenter(String name, Address address, ServiceMenu serviceMenu, TimeInterval schedule) {
        this.name = name;
        this.address = address;
        this.serviceMenu = serviceMenu;
        this.schedule = schedule;
        this.mechanics = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public ServiceMenu getServiceMenu() { return serviceMenu; }
    public void setServiceMenu(ServiceMenu serviceMenu) { this.serviceMenu = serviceMenu; }

    public TimeInterval getSchedule() { return schedule; }
    public void setSchedule(TimeInterval schedule) { this.schedule = schedule; }

    public ArrayList<Mechanic> getMechanics() { return mechanics; }

    public void addMechanic(Mechanic mechanic) {
        mechanics.add(mechanic);
    }

    public void display() {
        System.out.println("===== SERVICE CENTER =====");
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Schedule: " + schedule);
        serviceMenu.display();
        System.out.println("Mechanics:");
        for (Mechanic mechanic : mechanics) {
            System.out.println("\t- " + mechanic);
        }
    }

    @Override
    public String toString() {
        return String.format("ServiceCenter: %s | Address: %s | Menu: %s", name, address, serviceMenu);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ServiceCenter)) return false;
        ServiceCenter that = (ServiceCenter) o;
        return Objects.equals(name, that.name) &&
                Objects.equals(address, that.address) &&
                Objects.equals(serviceMenu, that.serviceMenu) &&
                Objects.equals(schedule, that.schedule) &&
                Objects.equals(mechanics, that.mechanics);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address, serviceMenu, schedule, mechanics);
    }
}
