package bookingSystem;

    public class Customer {

        // Attributes
        private int customerId;
        private String name;
        private String phone;
        private String email;
        private String password;

        // Constructor
        public Customer(int customerId, String name, String phone,
                        String email, String password) {

            this.customerId = customerId;
            this.name = name;
            this.phone = phone;
            this.email = email;
            this.password = password;
        }

        // Getters
        public int getCustomerId() {
            return customerId;
        }

        public String getName() {
            return name;
        }

        public String getPhone() {
            return phone;
        }

        public String getEmail() {
            return email;
        }

        public String getPassword() {
            return password;
        }

        // Setters
        public void setCustomerId(int customerId) {
            this.customerId = customerId;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        // Display customer details
        public void displayCustomer() {

            System.out.println("----------- CUSTOMER DETAILS -----------");
            System.out.println("Customer ID : " + customerId);
            System.out.println("Name        : " + name);
            System.out.println("Phone       : " + phone);
            System.out.println("Email       : " + email);
            System.out.println("----------------------------------------");
        }

        // Convert object to string
        @Override
        public String toString() {
            return "Customer{" +
                    "customerId=" + customerId +
                    ", name='" + name + '\'' +
                    ", phone='" + phone + '\'' +
                    ", email='" + email + '\'' +
                    '}';
        }
    }
