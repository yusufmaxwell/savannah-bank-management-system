package bookingSystem;

public class Motorcycle extends Vehicle{
        // Additional attribute specific to motorcycles
        private int engineCapacity;

        // Constructor
        public Motorcycle(int vehicleId, String brand, String model,
                          int capacity, double dailyRate,
                          boolean available, int engineCapacity) {

            super(vehicleId, brand, model, capacity, dailyRate, available);
            this.engineCapacity = engineCapacity;
        }

        // Getter
        public int getEngineCapacity() {
            return engineCapacity;
        }

        // Setter
        public void setEngineCapacity(int engineCapacity) {
            this.engineCapacity = engineCapacity;
        }

        // Display motorcycle details
        @Override
        public void displayVehicle() {

            super.displayVehicle();

            System.out.println("Vehicle Type    : Motorcycle");
            System.out.println("Engine Capacity : " + engineCapacity + " cc");
            System.out.println("====================================");
        }

        // Convert object to String
        @Override
        public String toString() {
            return "Motorcycle{" +
                    "vehicleId=" + getVehicleId() +
                    ", brand='" + getBrand() + '\'' +
                    ", model='" + getModel() + '\'' +
                    ", capacity=" + getCapacity() +
                    ", dailyRate=" + getDailyRate() +
                    ", available=" + isAvailable() +
                    ", engineCapacity=" + engineCapacity +
                    '}';
        }
    }

