package bookingSystem;

public class Vehicle {

        // Attributes
        private int vehicleId;
        private String brand;
        private String model;
        private int capacity;
        private double dailyRate;
        private boolean available;

        // Constructor
        public Vehicle(int vehicleId, String brand, String model,
                       int capacity, double dailyRate, boolean available) {

            this.vehicleId = vehicleId;
            this.brand = brand;
            this.model = model;
            this.capacity = capacity;
            this.dailyRate = dailyRate;
            this.available = available;
        }

        // Getters
        public int getVehicleId() {
            return vehicleId;
        }

        public String getBrand() {
            return brand;
        }

        public String getModel() {
            return model;
        }

        public int getCapacity() {
            return capacity;
        }

        public double getDailyRate() {
            return dailyRate;
        }

        public boolean isAvailable() {
            return available;
        }

        // Setters
        public void setVehicleId(int vehicleId) {
            this.vehicleId = vehicleId;
        }

        public void setBrand(String brand) {
            this.brand = brand;
        }

        public void setModel(String model) {
            this.model = model;
        }

        public void setCapacity(int capacity) {
            this.capacity = capacity;
        }

        public void setDailyRate(double dailyRate) {
            this.dailyRate = dailyRate;
        }

        public void setAvailable(boolean available) {
            this.available = available;
        }

        // Display vehicle details
        public void displayVehicle() {

            System.out.println("====================================");
            System.out.println("Vehicle ID : " + vehicleId);
            System.out.println("Brand      : " + brand);
            System.out.println("Model      : " + model);
            System.out.println("Capacity   : " + capacity + " Seats");
            System.out.println("Daily Rate : Ksh " + dailyRate);

            if (available) {
                System.out.println("Status     : Available");
            } else {
                System.out.println("Status     : Rented");
            }

            System.out.println("====================================");
        }

        // Returns vehicle details as a string
        @Override
        public String toString() {
            return "Vehicle{" +
                    "vehicleId=" + vehicleId +
                    ", brand='" + brand + '\'' +
                    ", model='" + model + '\'' +
                    ", capacity=" + capacity +
                    ", dailyRate=" + dailyRate +
                    ", available=" + available +
                    '}';
        }
    }
