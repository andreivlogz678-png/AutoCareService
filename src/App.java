import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Set;

public class App {
    // Method overloading: same method name, different parameter lists.
    public static int add(int a, int b) {
        return a + b;
    }

    public static String add(String firstName, String lastName) {
        return firstName + " " + lastName;
    }

    public static int add(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }

    public static void main(String[] args) {
        Address customerAddress = new Address("Bucharest", "Unirii", 64);
        Customer customer = new Customer(
                "Andrei Ionescu",
                "0712345678",
                "andrei_auto",
                "pass123",
                "andrei@email.com",
                customerAddress
        );
        customer.setServiceWalletAmount(1000);
        customer.setLoyaltyPoints(1500);

        Vehicle car = new Vehicle("Toyota", "Corolla", 2018, "B-123-ABC", 82000);
        customer.addVehicle(car);

        ServicePart oil = new ServicePart("5W-30 engine oil", 180);
        ServicePart oilFilter = new ServicePart("Oil filter", 60);
        ServicePart airFilter = new ServicePart("Air filter", 75, false);
        ServicePart brakePads = new ServicePart("Front brake pads", 260);
        ServicePart brakeCleaner = new ServicePart("Brake cleaner spray", 35, false);

        ArrayList<ServicePart> oilChangeParts = new ArrayList<>();
        oilChangeParts.add(oil);
        oilChangeParts.add(oilFilter);
        ServiceTask oilChange = new ServiceTask("Oil and filter change", 120, 45, oilChangeParts);

        ArrayList<ServicePart> inspectionParts = new ArrayList<>();
        inspectionParts.add(airFilter);
        ServiceTask inspection = new ServiceTask("Annual inspection package", 180, 60, inspectionParts);

        ArrayList<ServicePart> brakeParts = new ArrayList<>();
        brakeParts.add(brakePads);
        brakeParts.add(brakeCleaner);
        ServiceTask brakeReplacement = new ServiceTask("Front brake pad replacement", 220, 90, brakeParts);

        ArrayList<ServiceTask> services = new ArrayList<>();
        services.add(oilChange);
        services.add(inspection);
        services.add(brakeReplacement);
        ServiceMenu menu = new ServiceMenu("AutoCare Service Menu", services);

        Address centerAddress = new Address("Bucharest", "Calea Vitan", 102);
        ServiceCenter center = new ServiceCenter("AutoCare Express", centerAddress, menu, new TimeInterval("08:00", "18:00"));

        Mechanic mechanic = new Mechanic(
                "Mihai Popescu",
                "0722222222",
                "mihai_mechanic",
                "secure",
                "mihai@autocare.ro",
                "engine maintenance and brakes",
                7,
                new TimeInterval("09:00", "17:00")
        );
        center.addMechanic(mechanic);

        customer.display();
        customer.identify();
        System.out.println();

        center.display();
        System.out.println("Is the service center open at 10:30? " + center.getSchedule().contains(LocalTime.parse("10:30")));
        System.out.println();

        ArrayList<ServiceTask> selectedServices = new ArrayList<>();
        selectedServices.add(oilChange);
        selectedServices.add(brakeReplacement);

        Appointment appointment = new Appointment(
                customer,
                car,
                center,
                mechanic,
                selectedServices,
                LocalDate.now().plusDays(2)
        );
        appointment.confirm();
        appointment.display();

        System.out.println();
        System.out.println("Required parts for appointment:");
        Set<ServicePart> requiredParts = appointment.getAllRequiredParts();
        for (ServicePart part : requiredParts) {
            System.out.println("- " + part);
        }

        System.out.println();
        PaymentMethod walletPayment = new WalletPayment();
        boolean paid = appointment.completePayment(walletPayment);
        System.out.println("Payment successful? " + paid);
        System.out.println("Customer wallet after payment: " + customer.getServiceWalletAmount() + " RON");
        System.out.println("Customer loyalty points after appointment: " + customer.getLoyaltyPoints());

        System.out.println();
        appointment.display();

        System.out.println();
        System.out.println("Overloaded add examples:");
        System.out.println(add(10, 20));
        System.out.println(add("AutoCare", "Express"));
        System.out.println(add(new int[]{1, 2, 3, 4}));
    }
}
