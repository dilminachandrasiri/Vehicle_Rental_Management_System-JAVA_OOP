import java.util.ArrayList;
import java.io.*;

public class RentalService {

    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private double totalRentalIncome = 0.0;

    private static final String FILE_NAME = "vehicle.txt";

    //Constructor for automatically loads file when program starts
    public RentalService(){
        loadFromFile();
    }

    // Add vehicle
    public boolean addVehicle(Vehicle vehicle) {

        if (findVehicleById(vehicle.getVehicleId()) != null) {
            return false; // duplicate ID
        }

        vehicles.add(vehicle);
        return true;
    }

    // View all vehicles
    public void viewAllVehicles() {

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles available");
            return;
        }

        for (Vehicle v : vehicles) {
            System.out.println("-------------");
            v.displayDetails();
        }
    }

    // Rent vehicle
    public boolean rentVehicle(String id, int days) {

        Vehicle vehicle = findVehicleById(id);

        if (vehicle == null) {
            System.out.println("Vehicle not found");
            return false;
        }

        if (!vehicle.isAvailable()) {
            System.out.println("Vehicle is already rented");
            return false;
        }

        double cost = vehicle.calculateRentalCost(days);
        vehicle.rentVehicle();
        totalRentalIncome += cost;

        System.out.println("Rental Successful");
        System.out.println("Total cost: " + cost);

        return true;
    }

    // Return vehicle
    public boolean returnVehicle(String id) {

        Vehicle vehicle = findVehicleById(id);

        if (vehicle == null) {
            System.out.println("Vehicle not found");
            return false;
        }

        if (vehicle.isAvailable()) {
            System.out.println("Vehicle is already returned");
            return false;
        }

        vehicle.returnVehicle();
        return true;
    }

    // Search vehicle
    public Vehicle searchVehicle(String id) {
        return findVehicleById(id);
    }

    // Get income
    public double getTotalRentalIncome() {
        return totalRentalIncome;
    }

    // Private helper
    private Vehicle findVehicleById(String id) {

        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equalsIgnoreCase(id)) {
                return v;
            }
        }
        return null;
    }

    //======================================
    //============ Save To File=============

    public void saveToFile(){
        try(PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Vehicle v : vehicles) {

                writer.print(v.getVehicleType() + ",");
                writer.print(v.getVehicleId() + ",");
                writer.print(v.getBrand() + ",");
                writer.print(v.getModel() + ",");
                writer.print(v.getBaseRatePerDay() + ",");
                writer.print(v.isAvailable() + ",");

                if (v instanceof Car)
                    writer.println(((Car) v).getNumberOfSeats());
                else if (v instanceof Bike)
                    writer.println(((Bike) v).getEngineCapacity());
                else if (v instanceof Van)
                    writer.println(((Van) v).getCargoCapacityKg());
                else if (v instanceof Truck)
                    writer.println(((Truck) v).getLoadCapacityTons());
            }

            // Save income at the end
            writer.println("INCOME," + totalRentalIncome);

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    // =====================================================
    // ================= LOAD FROM FILE =====================
    // =====================================================
    private void loadFromFile() {

        File file = new File(FILE_NAME);

        if (!file.exists())
            return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                // Income line
                if (parts[0].equals("INCOME")) {
                    totalRentalIncome = Double.parseDouble(parts[1]);
                    continue;
                }

                Vehicle vehicle = null;

                switch (parts[0]) {

                    case "Car":
                        vehicle = new Car(
                                parts[1], parts[2], parts[3],
                                Double.parseDouble(parts[4]),
                                Integer.parseInt(parts[6])
                        );
                        break;

                    case "Bike":
                        vehicle = new Bike(
                                parts[1], parts[2], parts[3],
                                Double.parseDouble(parts[4]),
                                Integer.parseInt(parts[6])
                        );
                        break;

                    case "Van":
                        vehicle = new Van(
                                parts[1], parts[2], parts[3],
                                Double.parseDouble(parts[4]),
                                Double.parseDouble(parts[6])
                        );
                        break;

                    case "Truck":
                        vehicle = new Truck(
                                parts[1], parts[2], parts[3],
                                Double.parseDouble(parts[4]),
                                Double.parseDouble(parts[6])
                        );
                        break;
                }

                if (vehicle != null) {
                    vehicle.setAvailable(Boolean.parseBoolean(parts[5]));
                    vehicles.add(vehicle);
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading file.");
        }
    }
}

