package bookingSystem;
    public class Car extends Vehicle {

        // Additional attribute specific to cars
        private int numberOfDoors;

        // Constructor
        public Car(int vehicleId, String brand, String model,
                   int capacity, double dailyRate,
                   boolean available, int numberOfDoors) {

            super(vehicleId, brand, model, capacity, dailyRate, available);
            this.numberOfDoors = numberOfDoors;
        }

        // Getter
        public int getNumberOfDoors() {
            return numberOfDoors;
        }

        // Setter
        public void setNumberOfDoors(int numberOfDoors) {
            this.numberOfDoors = numberOfDoors;
        }

        // Display car details
        @Override
        public void displayVehicle() {

            super.displayVehicle();

            System.out.println("Vehicle Type : Car");
            System.out.println("Doors        : " + numberOfDoors);
            System.out.println("====================================");
        }

        // Convert object to String
        @Override
        public String toString() {
            return "Car{" +
                    "vehicleId=" + getVehicleId() +
                    ", brand='" + getBrand() + '\'' +
                    ", model='" + getModel() + '\'' +
                    ", capacity=" + getCapacity() +
                    ", dailyRate=" + getDailyRate() +
                    ", available=" + isAvailable() +
                    ", numberOfDoors=" + numberOfDoors +
                    '}';
        }
    }

