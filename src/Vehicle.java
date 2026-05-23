import java.util.Objects;

public class Vehicle {
    private String brand;
    private String model;
    private int year;
    private String licensePlate;
    private int mileageKm;

    public Vehicle(String brand, String model, int year, String licensePlate, int mileageKm) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.licensePlate = licensePlate;
        this.mileageKm = mileageKm;
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }

    public int getMileageKm() { return mileageKm; }
    public void setMileageKm(int mileageKm) { this.mileageKm = mileageKm; }

    public void display() {
        System.out.println("Vehicle: " + this);
    }

    @Override
    public String toString() {
        return String.format("%s %s (%d), plate %s, %d km", brand, model, year, licensePlate, mileageKm);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicle)) return false;
        Vehicle vehicle = (Vehicle) o;
        return year == vehicle.year &&
                mileageKm == vehicle.mileageKm &&
                Objects.equals(brand, vehicle.brand) &&
                Objects.equals(model, vehicle.model) &&
                Objects.equals(licensePlate, vehicle.licensePlate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, model, year, licensePlate, mileageKm);
    }
}
