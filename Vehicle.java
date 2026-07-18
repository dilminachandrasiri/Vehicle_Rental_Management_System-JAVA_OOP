// Abstract class Vehicle
public abstract class Vehicle {

    // Private Attributes
    private String vehicleId;
    private String brand;
    private String model;
    private double baseRatePerDay;
    private boolean isAvailable;

    //Parametrized Constructor
    //Not add boolean isAvailable, inside in the parenthesis in  constructor.
    //Reason: availability is a system controlled state. Not a user should decide when creating a vehicle.

    public Vehicle(String vehicleId, String brand, String model, double baseRatePerDay){
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.baseRatePerDay = baseRatePerDay;
        this.isAvailable = true; //default true value
    }

    //getter for vehicleId
    public String getVehicleId(){
        return vehicleId;
    }

    //setter for vehicleId
    public void setVehicleId(String vehicleId){
        this.vehicleId = vehicleId;
    }

    //getter for brand
    public String getBrand(){
        return brand;
    }

    //setter for brand
    public void setBrand(String brand){
        this.brand = brand;
    }

    //getter for model
    public String getModel(){
        return model;
    }

    //setter for model
    public void setModel(String model){
        this.model = model;
    }

    //getter for baseRatePerDay
    public double getBaseRatePerDay(){
        return baseRatePerDay;
    }

    //setter for baseRatePerDay
    public void setBaseRatePerDay(double baseRatePerDay){
        this.baseRatePerDay = baseRatePerDay;
    }

    //getter for isAvailable
    //Reason: getter format for the boolean is isX()
    public boolean isAvailable(){
        return isAvailable;
    }

    //setter for isAvailable
    public void setAvailable(boolean available){
        isAvailable = available;
    }

    public abstract String getVehicleType();

    protected double calculateBaseCost(int days){
        return baseRatePerDay * days;
    }

    //Display vehicle details
    public void displayDetails(){
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Base Rate Per Day: " + baseRatePerDay);
        System.out.println("Available: " + isAvailable);
        System.out.println("Type: " + getVehicleType()); //Polymorphic call
    }

    // Rent vehicle
    public void rentVehicle(){
        if (isAvailable){
            isAvailable = false;
            System.out.println("Vehicle rented successfully");
        }else{
            System.out.println("Vehicle is not available");
        }
    }

    // Return vehicle
    public void returnVehicle(){
        isAvailable = true;
        System.out.println("Vehicle returned successfully");
    }

    // Abstract method
    public abstract double calculateRentalCost(int days);
}

