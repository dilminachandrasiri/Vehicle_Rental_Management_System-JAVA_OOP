//Extends Vehicle class
public class Car extends Vehicle {

    // Private Attributes
    private int numberOfSeats;

    //Parametrized Constructor
    public Car(String vehicleId, String brand, String model, double baseRatePerDay, int numberOfSeats){
        super(vehicleId, brand, model, baseRatePerDay);
        this.numberOfSeats = numberOfSeats;
    }

    //getters and setters
    public int getNumberOfSeats(){
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats){
        this.numberOfSeats = numberOfSeats;
    }

    public String getVehicleType(){
        return "Car";
    }

    public void displayDetails(){
        super.displayDetails();
        System.out.println("Seats :" + numberOfSeats);
    }

    //Rental cost calculation
    public double calculateRentalCost(int days){
        return calculateBaseCost(days) + (numberOfSeats * 200 * days);
    }
}

