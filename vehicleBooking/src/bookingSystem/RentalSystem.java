package bookingSystem;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

    public class RentalSystem {

        private ArrayList<Vehicle> vehicles;
        private ArrayList<Customer> customers;
        private ArrayList<Booking> bookings;

        private Scanner input;

        public RentalSystem() {
            vehicles = new ArrayList<>();
            customers = new ArrayList<>();
            bookings = new ArrayList<>();
            input = new Scanner(System.in);

            loadSampleData();
        }

        // ================= SAMPLE DATA =================
        private void loadSampleData() {

            vehicles.add(new Vehicle(1, "Toyota", "Corolla", 5, 3500, true));
            vehicles.add(new Vehicle(2, "Nissan", "Note", 5, 3000, true));
            vehicles.add(new Vehicle(3, "Isuzu", "D-Max", 2, 5500, true));
            vehicles.add(new Vehicle(4, "Honda", "CBR", 2, 2000, true));

            customers.add(new Customer(1, "John", "0712345678",
                    "john@gmail.com", "1234"));
        }

        // ================= REGISTER CUSTOMER =================
        public void registerCustomer() {

            try {

                System.out.print("Customer ID: ");
                int id = input.nextInt();
                input.nextLine();

                System.out.print("Customer Name: ");
                String name = input.nextLine();

                System.out.print("Phone: ");
                String phone = input.nextLine();

                System.out.print("Email: ");
                String email = input.nextLine();

                System.out.print("Password: ");
                String password = input.nextLine();

                customers.add(new Customer(id, name, phone, email, password));

                System.out.println("\nCustomer Registered Successfully.");

            } catch (InputMismatchException e) {

                System.out.println("Invalid Input.");
                input.nextLine();
            }
        }

        // ================= CUSTOMER LOGIN =================
        public boolean loginCustomer() {

            input.nextLine();

            System.out.print("Email: ");
            String email = input.nextLine();

            System.out.print("Password: ");
            String password = input.nextLine();

            for (Customer c : customers) {

                if (c.getEmail().equalsIgnoreCase(email)
                        && c.getPassword().equals(password)) {

                    System.out.println("Login Successful.");
                    return true;
                }
            }

            System.out.println("Invalid Login Credentials.");
            return false;
        }

        // ================= ADD VEHICLE =================
        public void addVehicle() {

            try {

                System.out.print("Vehicle ID: ");
                int id = input.nextInt();
                input.nextLine();

                for (Vehicle v : vehicles) {
                    if (v.getVehicleId() == id) {
                        System.out.println("Vehicle ID already exists.");
                        return;
                    }
                }

                System.out.print("Brand: ");
                String brand = input.nextLine();

                System.out.print("Model: ");
                String model = input.nextLine();

                System.out.print("Capacity: ");
                int capacity = input.nextInt();

                System.out.print("Daily Rate: ");
                double rate = input.nextDouble();

                vehicles.add(new Vehicle(id, brand, model,
                        capacity, rate, true));

                System.out.println("Vehicle Added Successfully.");

            } catch (InputMismatchException e) {

                System.out.println("Invalid Input.");
                input.nextLine();
            }
        }

        // ================= DISPLAY VEHICLES =================
        public void displayVehicles() {

            if (vehicles.isEmpty()) {

                System.out.println("No Vehicles Available.");
                return;
            }

            for (Vehicle v : vehicles) {

                v.displayVehicle();
                System.out.println("-----------------------------");
            }
        }

        // ================= SEARCH VEHICLE =================
        public void searchVehicle() {

            input.nextLine();

            System.out.print("Enter Brand or Model: ");

            String search = input.nextLine();

            boolean found = false;

            for (Vehicle v : vehicles) {

                if (v.getBrand().equalsIgnoreCase(search)
                        || v.getModel().equalsIgnoreCase(search)) {

                    v.displayVehicle();
                    found = true;
                }
            }

            if (!found) {

                System.out.println("Vehicle Not Found.");
            }
        }

        // ================= UPDATE VEHICLE =================
        public void updateVehicle() {

            System.out.print("Vehicle ID: ");

            int id = input.nextInt();

            for (Vehicle v : vehicles) {

                if (v.getVehicleId() == id) {

                    input.nextLine();

                    System.out.print("New Brand: ");
                    v.setBrand(input.nextLine());

                    System.out.print("New Model: ");
                    v.setModel(input.nextLine());

                    System.out.print("New Daily Rate: ");
                    v.setDailyRate(input.nextDouble());

                    System.out.println("Vehicle Updated Successfully.");

                    return;
                }
            }

            System.out.println("Vehicle Not Found.");
        }

        // ================= DELETE VEHICLE =================
        public void deleteVehicle() {

            System.out.print("Vehicle ID: ");

            int id = input.nextInt();

            Vehicle removeVehicle = null;

            for (Vehicle v : vehicles) {

                if (v.getVehicleId() == id) {

                    removeVehicle = v;
                    break;
                }
            }

            if (removeVehicle != null) {

                vehicles.remove(removeVehicle);

                System.out.println("Vehicle Deleted Successfully.");

            } else {

                System.out.println("Vehicle Not Found.");
            }
        }

        // ================= BOOK VEHICLE =================
        public void bookVehicle() {

            input.nextLine();

            System.out.print("Customer Email: ");
            String email = input.nextLine();

            Customer customer = null;

            for (Customer c : customers) {

                if (c.getEmail().equalsIgnoreCase(email)) {

                    customer = c;
                    break;
                }
            }

            if (customer == null) {

                System.out.println("Customer Not Found.");
                return;
            }

            System.out.print("Vehicle ID: ");

            int id = input.nextInt();

            Vehicle vehicle = null;

            for (Vehicle v : vehicles) {

                if (v.getVehicleId() == id) {

                    vehicle = v;
                    break;
                }
            }

            if (vehicle == null) {

                System.out.println("Vehicle Not Found.");
                return;
            }

            if (!vehicle.isAvailable()) {

                System.out.println("Vehicle Already Booked.");
                return;
            }

            System.out.print("Rental Days: ");

            int days = input.nextInt();

            Booking booking =
                    new Booking(bookings.size() + 1,
                            customer,
                            vehicle,
                            days);

            bookings.add(booking);

            vehicle.setAvailable(false);

            System.out.println("\nBooking Successful.");

            booking.displayBooking();
        }

        // ================= RETURN VEHICLE =================
        public void returnVehicle() {

            System.out.print("Vehicle ID: ");

            int id = input.nextInt();

            for (Vehicle v : vehicles) {

                if (v.getVehicleId() == id) {

                    if (v.isAvailable()) {

                        System.out.println("Vehicle is already available.");

                    } else {

                        v.setAvailable(true);

                        System.out.println("Vehicle Returned Successfully.");
                    }

                    return;
                }
            }

            System.out.println("Vehicle Not Found.");
        }

        // ================= VIEW BOOKINGS =================
        public void viewBookings() {

            if (bookings.isEmpty()) {

                System.out.println("No Bookings Available.");
                return;
            }

            for (Booking b : bookings) {

                b.displayBooking();

                System.out.println("----------------------------------");
            }
        }

        // ================= REPORT =================
        public void generateReport() {

            int available = 0;
            int rented = 0;

            for (Vehicle v : vehicles) {

                if (v.isAvailable()) {
                    available++;
                } else {
                    rented++;
                }
            }

            System.out.println("\n========= SMART RIDE REPORT =========");
            System.out.println("Total Vehicles : " + vehicles.size());
            System.out.println("Available      : " + available);
            System.out.println("Rented         : " + rented);
            System.out.println("Customers      : " + customers.size());
            System.out.println("Bookings       : " + bookings.size());
            System.out.println("=====================================");
        }
    }

