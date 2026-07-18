//Extends Vehicle class
public class Truck extends Vehicle {
    private double loadCapacityTons;

    public Truck(String vehicleId, String brand, String model, double baseRatePerDay, double loadCapacityTons){
        super(vehicleId, brand, model, baseRatePerDay);
        this.loadCapacityTons = loadCapacityTons;
    }

    //getter for loadCapacityTons
    public double getLoadCapacityTons(){
        return loadCapacityTons;
    }

    //setter for loadCapacityTons
    public void setLoadCapacityTons(double loadCapacityTons){
        this.loadCapacityTons = loadCapacityTons;
    }

    public String getVehicleType(){
        return "Truck";
    }

    //Display Truck Details

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Load Capacity (Tons): "+ loadCapacityTons);
    }

    //Custom pricing logic

    @Override
    public double calculateRentalCost(int days) {
        return calculateBaseCost(days)+ (loadCapacityTons * 50 * days);
    }
}
