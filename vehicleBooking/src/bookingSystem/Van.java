package bookingSystem;

public class Van extends Vehicle{

        // Additional attribute specific to vans
        private double cargoCapacity;

        // Constructor
        public Van(int vehicleId, String brand, String model,
                   int capacity, double dailyRate,
                   boolean available, double cargoCapacity) {

            super(vehicleId, brand, model, capacity, dailyRate, available);
            this.cargoCapacity = cargoCapacity;
        }

        // Getter
        public double getCargoCapacity() {
            return cargoCapacity;
        }

        // Setter
        public void setCargoCapacity(double cargoCapacity) {
            this.cargoCapacity = cargoCapacity;
        }

        // Display van details
        @Override
        public void displayVehicle() {

            super.displayVehicle();

            System.out.println("Vehicle Type   : Van");
            System.out.println("Cargo Capacity : " + cargoCapacity + " kg");
            System.out.println("====================================");
        }

        // Convert object to String
        @Override
        public String toString() {
            return "Van{" +
                    "vehicleId=" + getVehicleId() +
                    ", brand='" + getBrand() + '\'' +
                    ", model='" + getModel() + '\'' +
                    ", capacity=" + getCapacity() +
                    ", dailyRate=" + getDailyRate() +
                    ", available=" + isAvailable() +
                    ", cargoCapacity=" + cargoCapacity +
                    '}';
        }
    }

