package bookingSystem;

import java.util.InputMismatchException;
import java.util.Scanner;

    public class Main {

        public static void main(String[] args) {

            RentalSystem system = new RentalSystem();
            Scanner input = new Scanner(System.in);

            int choice = 0;

            do {

                System.out.println("\n========================================");
                System.out.println("   SMART RIDE VEHICLE RENTAL SYSTEM");
                System.out.println("========================================");
                System.out.println("1. Register Customer");
                System.out.println("2. Customer Login");
                System.out.println("3. Add Vehicle");
                System.out.println("4. View All Vehicles");
                System.out.println("5. Search Vehicle");
                System.out.println("6. Book Vehicle");
                System.out.println("7. Return Vehicle");
                System.out.println("8. Update Vehicle");
                System.out.println("9. Delete Vehicle");
                System.out.println("10. View Bookings");
                System.out.println("11. Generate Report");
                System.out.println("12. Exit");
                System.out.println("========================================");
                System.out.print("Enter your choice: ");

                try {

                    choice = input.nextInt();

                    switch (choice) {

                        case 1:
                            system.registerCustomer();
                            break;

                        case 2:
                            system.loginCustomer();
                            break;

                        case 3:
                            system.addVehicle();
                            break;

                        case 4:
                            system.displayVehicles();
                            break;

                        case 5:
                            system.searchVehicle();
                            break;

                        case 6:
                            system.bookVehicle();
                            break;

                        case 7:
                            system.returnVehicle();
                            break;

                        case 8:
                            system.updateVehicle();
                            break;

                        case 9:
                            system.deleteVehicle();
                            break;

                        case 10:
                            system.viewBookings();
                            break;

                        case 11:
                            system.generateReport();
                            break;

                        case 12:
                            System.out.println("\n========================================");
                            System.out.println(" Thank you for using SmartRide System.");
                            System.out.println(" Goodbye!");
                            System.out.println("========================================");
                            break;

                        default:
                            System.out.println("Invalid choice! Please choose between 1 and 12.");
                    }

                } catch (InputMismatchException e) {

                    System.out.println("Invalid input! Please enter numbers only.");
                    input.nextLine(); // Clear invalid input
                }

            } while (choice != 12);

            input.close();

        }
    }

