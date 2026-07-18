//Extends Vehicle class
public class Bike extends Vehicle{

    private int engineCapacity;

    public Bike(String vehicleId, String brand, String model, double baseRatePerDay, int engineCapacity){
        super(vehicleId,brand,model,baseRatePerDay);
        this.engineCapacity = engineCapacity;
    }

    public int getEngineCapacity(){
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity){
        this.engineCapacity = engineCapacity;
    }

    public String getVehicleType(){
        return "Bike";
    }

    public void displayDetails(){
        super.displayDetails();
        System.out.println("Engine capacity: "+ engineCapacity);
    }

    public double calculateRentalCost(int days){
        return calculateBaseCost(days) + (engineCapacity * 0.5 * days);
    }
}


