package bookingSystem;

public class Booking {

        // Attributes
        private int bookingId;
        private Customer customer;
        private Vehicle vehicle;
        private int rentalDays;
        private double totalCost;

        // Constructor
        public Booking(int bookingId, Customer customer,
                       Vehicle vehicle, int rentalDays) {

            this.bookingId = bookingId;
            this.customer = customer;
            this.vehicle = vehicle;
            this.rentalDays = rentalDays;
            this.totalCost = calculateCharges();
        }

        // Calculate total rental charges
        public double calculateCharges() {
            return vehicle.getDailyRate() * rentalDays;
        }

        // Getters
        public int getBookingId() {
            return bookingId;
        }

        public Customer getCustomer() {
            return customer;
        }

        public Vehicle getVehicle() {
            return vehicle;
        }

        public int getRentalDays() {
            return rentalDays;
        }

        public double getTotalCost() {
            return totalCost;
        }

        // Setters
        public void setRentalDays(int rentalDays) {
            this.rentalDays = rentalDays;
            this.totalCost = calculateCharges();
        }

        public void setVehicle(Vehicle vehicle) {
            this.vehicle = vehicle;
            this.totalCost = calculateCharges();
        }

        public void setCustomer(Customer customer) {
            this.customer = customer;
        }

        // Display booking details
        public void displayBooking() {

            System.out.println("\n========================================");
            System.out.println("         BOOKING RECEIPT");
            System.out.println("========================================");

            System.out.println("Booking ID : " + bookingId);

            System.out.println("\nCUSTOMER DETAILS");
            System.out.println("----------------------------------------");
            System.out.println("Customer ID : " + customer.getCustomerId());
            System.out.println("Name        : " + customer.getName());
            System.out.println("Phone       : " + customer.getPhone());
            System.out.println("Email       : " + customer.getEmail());

            System.out.println("\nVEHICLE DETAILS");
            System.out.println("----------------------------------------");
            System.out.println("Vehicle ID  : " + vehicle.getVehicleId());
            System.out.println("Brand       : " + vehicle.getBrand());
            System.out.println("Model       : " + vehicle.getModel());
            System.out.println("Daily Rate  : Ksh " + vehicle.getDailyRate());

            System.out.println("\nRENTAL DETAILS");
            System.out.println("----------------------------------------");
            System.out.println("Rental Days : " + rentalDays);
            System.out.println("Total Cost  : Ksh " + totalCost);

            System.out.println("========================================");
        }

        // Convert booking object to string
        @Override
        public String toString() {
            return "Booking{" +
                    "bookingId=" + bookingId +
                    ", customer=" + customer.getName() +
                    ", vehicle=" + vehicle.getBrand() + " " + vehicle.getModel() +
                    ", rentalDays=" + rentalDays +
                    ", totalCost=" + totalCost +
                    '}';
        }
    }