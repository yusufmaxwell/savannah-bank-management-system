package bookingSystem;

public class Admin {

        // Attributes
        private int adminId;
        private String username;
        private String password;

        // Constructor
        public Admin(int adminId, String username, String password) {
            this.adminId = adminId;
            this.username = username;
            this.password = password;
        }

        // Getters
        public int getAdminId() {
            return adminId;
        }

        public String getUsername() {
            return username;
        }

        public String getPassword() {
            return password;
        }

        // Setters
        public void setAdminId(int adminId) {
            this.adminId = adminId;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        // Login Method
        public boolean login(String username, String password) {

            if (this.username.equals(username) &&
                    this.password.equals(password)) {

                return true;
            }

            return false;
        }

        // Display Admin Details
        public void displayAdmin() {

            System.out.println("\n========== ADMIN DETAILS ==========");
            System.out.println("Admin ID : " + adminId);
            System.out.println("Username : " + username);
            System.out.println("===================================");
        }

        // Convert object to String
        @Override
        public String toString() {
            return "Admin{" +
                    "adminId=" + adminId +
                    ", username='" + username + '\'' +
                    '}';
        }
    }

