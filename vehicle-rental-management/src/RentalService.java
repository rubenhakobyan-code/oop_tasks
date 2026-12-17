import java.util.ArrayList;

public class RentalService {

    private final ArrayList<Vehicle> vehicles = new ArrayList<>();
    private final ArrayList<Customer> customers = new ArrayList<>();
    private final ArrayList<Rental> rentals = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public Vehicle findVehicleById(int id) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getId() == id) {
                return vehicle;
            }
        }
        return null;
    }

    public Customer findCustomerById(int id) {
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        return null;
    }

    public ArrayList<Vehicle> getAvailableVehicles() {
        ArrayList<Vehicle> available = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getStatus() == VehicleStatus.AVAILABLE) {
                available.add(vehicle);
            }
        }
        return available;
    }

    public Rental rentVehicle(int customerId, int vehicleId, int days) {
        Customer customer = findCustomerById(customerId);
        Vehicle vehicle = findVehicleById(vehicleId);

        if (customer == null || vehicle == null || vehicle.getStatus() != VehicleStatus.AVAILABLE) {
            return null;
        }

        double price = vehicle.calculateRentalPrice(days);
        vehicle.rent();

        Rental rental = new Rental(rentals.size() + 1, customer, vehicle, days, price);
        rentals.add(rental);
        return rental;
    }

    public boolean returnVehicle(int vehicleId) {
        Vehicle vehicle = findVehicleById(vehicleId);
        if (vehicle == null) {
            return false;
        }
        vehicle.returnVehicle();
        return true;
    }

    public ArrayList<Rental> findRentalsByCustomer(int customerId) {
        ArrayList<Rental> result = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getCustomer().getId() == customerId) {
                result.add(rental);
            }
        }
        return result;
    }

    public double calculateTotalRevenue() {
        double total = 0;
        for (Rental rental : rentals) {
            total += rental.getTotalPrice();
        }
        return total;
    }

    public void printVehicleInformation() {
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getVehicleDetails());
        }
    }
}

