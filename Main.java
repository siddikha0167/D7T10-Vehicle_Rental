import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        VehicleDAO dao = new VehicleDAO();

        int choice;

        do {

            System.out.println("\n===== VEHICLE RENTAL MANAGEMENT =====");

            System.out.println("1. Add Vehicle");
            System.out.println("2. Display Available Vehicles");
            System.out.println("3. Search Vehicle By ID");
            System.out.println("4. Rent Vehicle");
            System.out.println("5. Display Rental Charges");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Vehicle Name: ");
                    String name = sc.nextLine();

                    System.out.println("1. Car");
                    System.out.println("2. Bike");
                    System.out.println("3. Truck");

                    System.out.print("Select Vehicle Type: ");
                    int type = sc.nextInt();

                    System.out.print("Enter Rent Per Day: ");
                    double rent = sc.nextDouble();

                    Vehicle v = null;

                    switch (type) {

                        case 1:
                            v = new Car(0, name, rent, "Available");
                            break;

                        case 2:
                            v = new Bike(0, name, rent, "Available");
                            break;

                        case 3:
                            v = new Truck(0, name, rent, "Available");
                            break;

                        default:
                            System.out.println("Invalid Vehicle Type!");
                    }

                    if (v != null) {
                        dao.insertVehicle(v);
                    }

                    break;

                case 2:

                    dao.displayAvailableVehicles();

                    break;

                case 3:

                    System.out.print("Enter Vehicle ID: ");
                    int id = sc.nextInt();

                    Vehicle vehicle = dao.searchVehicle(id);

                    if (vehicle != null) {

                        System.out.println("Vehicle Name: " +
                            vehicle.getVehicleName());

                        System.out.println("Vehicle Type: " +
                            vehicle.getVehicleType());

                        System.out.println("Rent Per Day: " +
                            vehicle.getRentPerDay());

                        System.out.println("Availability: " +
                            vehicle.getAvailability());

                    } else {

                        System.out.println("Vehicle not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Vehicle ID: ");
                    int vehicleId = sc.nextInt();

                    Vehicle rented = dao.searchVehicle(vehicleId);

                    if (rented != null &&
                        rented.getAvailability().equalsIgnoreCase("Available")) {

                        dao.updateAvailability(vehicleId, "Rented");

                    } else {

                        System.out.println("Vehicle not available!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Vehicle ID: ");
                    int searchId = sc.nextInt();

                    Vehicle selected = dao.searchVehicle(searchId);

                    if (selected != null) {

                        if (!selected.getAvailability()
                                .equalsIgnoreCase("Available")) {

                            System.out.println("Vehicle is already rented.");
                            break;
                        }

                        System.out.print("Enter Number of Days: ");
                        int days = sc.nextInt();

                        if (days <= 0) {
                            System.out.println("Enter valid rental days!");
                            break;
                        }

                        double total = selected.calculateRent(days);

                        System.out.println("\nVehicle Name: " +
                            selected.getVehicleName());

                        System.out.println("Vehicle Type: " +
                            selected.getVehicleType());

                        System.out.println("Total Rental Charges: Rs." +
                            total);

                    } else {

                        System.out.println("Vehicle not found!");
                    }

                    break;

                case 6:

                    System.out.println("Thank you!");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}