public class Car extends Vehicle {

    private int numberOfDoors;
    private boolean automatic;

    public Car(int id, String brand, String model, double pricePerDay, int numberOfDoors, boolean automatic) {
        super(id, brand, model, pricePerDay);
        this.numberOfDoors = numberOfDoors;
        this.automatic = automatic;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }

    public boolean isAutomatic() {
        return automatic;
    }

    public void setAutomatic(boolean automatic) {
        this.automatic = automatic;
    }

    @Override
    public String getVehicleDetails() {
        String transmission;
        if (automatic) {
            transmission = "Automatic";
        } else {
            transmission = "Manual";
        }
        return "Car: " + getBrand() + " " + getModel()
                + " | Status: " + getStatus()
                + " | Doors: " + numberOfDoors
                + " | Transmission: " + transmission;
    }

    @Override
    public double calculateRentalPrice(int days) {
        return getPricePerDay() * days;
    }

    @Override
    public void rent() {
        setStatus(VehicleStatus.RENTED);
    }

    @Override
    public void returnVehicle() {
        setStatus(VehicleStatus.AVAILABLE);
    }
}

