public class RegistrationTester {
    public static void main(String[] args) {
        Registration reg = new Registration();
        reg.setEmail("subash@yahoo.com");
        System.out.println("Email: " + reg.getEmail());
        reg.setUserName("deep123");
        System.out.println("UserName: " + reg.getUserName());
        reg.setPassword("bash123");
        System.out.println("Password: " + reg.getPassword());


    }
}

