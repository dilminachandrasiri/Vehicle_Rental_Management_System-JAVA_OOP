import java.util.Scanner;
import java.util.InputMismatchException;

public class RentalApp {

    private static RentalService rentalService = new RentalService();

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n=====================================");
            System.out.println("======= Vehicle Rental System =======");
            System.out.println("=====================================");
            System.out.println("1. Add a Vehicle ");
            System.out.println("2. View All Vehicles");
            System.out.println("3. Rent a Vehicle");
            System.out.println("4. Return a Vehicle");
            System.out.println("5. Search Vehicle by ID");
            System.out.println("6. View Total Vehicle Income");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = input.nextInt();
                input.nextLine();

                if (choice < 1 || choice > 7) {
                    System.out.println("Invalid choice! Select 1-7.");
                    continue;
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Enter a number.");
                input.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.println("Select vehicle type:");
                    System.out.println("1. Car");
                    System.out.println("2. Bike");
                    System.out.println("3. Van");
                    System.out.println("4. Truck");

                    int type = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Vehicle ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter Brand: ");
                    String brand = input.nextLine();

                    System.out.print("Enter Model: ");
                    String model = input.nextLine();

                    System.out.print("Enter Base Rate per Day: ");
                    double rate = input.nextDouble();
                    input.nextLine();

                    Vehicle vehicle = null;

                    switch (type) {
                        case 1:
                            System.out.print("Enter Number of Seats: ");
                            int seats = input.nextInt();
                            input.nextLine();
                            vehicle = new Car(id, brand, model, rate, seats);
                            break;

                        case 2:
                            System.out.print("Enter Engine Capacity: ");
                            int cc = input.nextInt();
                            input.nextLine();
                            vehicle = new Bike(id, brand, model, rate, cc);
                            break;

                        case 3:
                            System.out.print("Enter Cargo Capacity: ");
                            double cargo = input.nextDouble();
                            input.nextLine();
                            vehicle = new Van(id, brand, model, rate, cargo);
                            break;

                        case 4:
                            System.out.print("Enter Load Capacity: ");
                            double load = input.nextDouble();
                            input.nextLine();
                            vehicle = new Truck(id, brand, model, rate, load);
                            break;

                        default:
                            System.out.println("Invalid vehicle type");
                            continue;
                    }

                    if (rentalService.addVehicle(vehicle)) {
                        System.out.println("Vehicle added successfully");
                    } else {
                        System.out.println("Vehicle ID already exists");
                    }
                    break;

                case 2:
                    rentalService.viewAllVehicles();
                    break;

                case 3:
                    System.out.print("Enter vehicle ID: ");
                    String rentId = input.nextLine();

                    System.out.print("Enter number of days: ");
                    int days = input.nextInt();
                    input.nextLine();

                    if (days <= 0) {
                        System.out.println("Days must be greater than zero.");
                        break;
                    }

                    rentalService.rentVehicle(rentId, days);
                    break;

                case 4:
                    System.out.print("Enter vehicle ID: ");
                    String returnId = input.nextLine();
                    rentalService.returnVehicle(returnId);
                    break;

                case 5:
                    System.out.print("Enter vehicle ID: ");
                    String searchId = input.nextLine();

                    Vehicle found = rentalService.searchVehicle(searchId);

                    if (found == null) {
                        System.out.println("Vehicle not found");
                    } else {
                        found.displayDetails();
                    }
                    break;

                case 6:
                    System.out.println("Total Rental Income: "
                            + rentalService.getTotalRentalIncome());
                    break;

                case 7:
                    rentalService.saveToFile();
                    System.out.println("Exiting system...");
                    break;
            }

        } while (choice != 7);

        input.close();
    }
}