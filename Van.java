//Extends Vehicle class
public class Van extends Vehicle{
    private double cargoCapacityKg;

    public Van(String vehicleId, String brand, String model, double baseRatePerDay, double cargoCapacityKg){
        super(vehicleId, brand,model,baseRatePerDay);
        this.cargoCapacityKg=cargoCapacityKg;
    }

    public double getCargoCapacityKg(){
        return cargoCapacityKg;
    }

    public void setCargoCapacityKg(double cargoCapacityKg){
        this.cargoCapacityKg = cargoCapacityKg;
    }

    public String getVehicleType(){
        return "Van";
    }

    public void displayDetails(){
        super.displayDetails();
        System.out.println("Cargo Kg : " + cargoCapacityKg);
    }

    public double calculateRentalCost(int days){
        return calculateBaseCost(days)+ (cargoCapacityKg * 0.2 * days);
    }
}
