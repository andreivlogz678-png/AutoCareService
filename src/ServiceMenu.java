import java.util.ArrayList;
import java.util.Objects;

public class ServiceMenu {
    private String name;
    private ArrayList<ServiceTask> services;

    public ServiceMenu(String name, ArrayList<ServiceTask> services) {
        this.name = name;
        this.services = services;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ArrayList<ServiceTask> getServices() { return services; }
    public void setServices(ArrayList<ServiceTask> services) { this.services = services; }

    public void display() {
        System.out.println("===== " + name + " =====");
        for (ServiceTask service : services) {
            System.out.println("- " + service);
        }
    }

    @Override
    public String toString() {
        return name + " with " + services.size() + " services";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ServiceMenu)) return false;
        ServiceMenu that = (ServiceMenu) o;
        return Objects.equals(name, that.name) && Objects.equals(services, that.services);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, services);
    }
}
