public class Motorcycle extends Vehicle {

    private int engineCapacity;

    public Motorcycle(int id, String brand, String model, double pricePerDay, int engineCapacity) {
        super(id, brand, model, pricePerDay);
        this.engineCapacity = engineCapacity;
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    @Override
    public String getVehicleDetails() {
        return "Motorcycle: " + getBrand() + " " + getModel()
                + " | Status: " + getStatus()
                + " | Engine: " + engineCapacity + " cc";
    }

    @Override
    public double calculateRentalPrice(int days) {
        double basePrice = getPricePerDay() * days;
        return basePrice - basePrice * 0.10;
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

