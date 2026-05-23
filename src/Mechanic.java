import java.util.Objects;

public class Mechanic extends User {
    private String specialization;
    private int yearsOfExperience;
    private TimeInterval schedule;

    public Mechanic(String name, String phone, String username, String password, String email,
                    String specialization, int yearsOfExperience, TimeInterval schedule) {
        super(name, phone, username, password, email);
        this.specialization = specialization;
        this.yearsOfExperience = yearsOfExperience;
        this.schedule = schedule;
    }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public int getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(int yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }

    public TimeInterval getSchedule() { return schedule; }
    public void setSchedule(TimeInterval schedule) { this.schedule = schedule; }

    @Override
    public void identify() {
        System.out.println("I am a mechanic specialized in " + specialization + ".");
    }

    @Override
    public void display() {
        System.out.println("----- MECHANIC -----");
        System.out.println("Name: " + getName());
        System.out.println("Specialization: " + specialization);
        System.out.println("Experience: " + yearsOfExperience + " years");
        System.out.println("Schedule: " + schedule);
    }

    @Override
    public String toString() {
        return String.format("Mechanic: %s | %s | %d years", getName(), specialization, yearsOfExperience);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Mechanic)) return false;
        if (!super.equals(o)) return false;
        Mechanic mechanic = (Mechanic) o;
        return yearsOfExperience == mechanic.yearsOfExperience &&
                Objects.equals(specialization, mechanic.specialization) &&
                Objects.equals(schedule, mechanic.schedule);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), specialization, yearsOfExperience, schedule);
    }
}
