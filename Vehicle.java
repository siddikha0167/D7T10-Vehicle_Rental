public abstract class Vehicle {

    protected int vehicleId;
    protected String vehicleName;
    protected String vehicleType;
    protected double rentPerDay;
    protected String availability;

    public Vehicle(int vehicleId, String vehicleName,
                   String vehicleType, double rentPerDay,
                   String availability) {

        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.vehicleType = vehicleType;
        this.rentPerDay = rentPerDay;
        this.availability = availability;
    }

    public abstract double calculateRent(int days);

    public int getVehicleId() {
        return vehicleId;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public String getAvailability() {
        return availability;
    }
}