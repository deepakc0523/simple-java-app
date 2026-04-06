public class App {
    public static int add(int a, int b) {
        return a + b;
    }

    // Secure authentication with Password + OTP
    public static boolean authenticate(String username, String password, String otp) {
        // Hardcoded credentials for simplicity
        String validUser = "admin";
        String validPass = "password123";
        String validOtp = "123456";

        if (username == null || password == null || otp == null) {
            return false;
        }

        return username.equals(validUser) && password.equals(validPass) && otp.equals(validOtp);
    }

    public static void main(String[] args) {
        System.out.println("CI/CD Running...");
    }
}