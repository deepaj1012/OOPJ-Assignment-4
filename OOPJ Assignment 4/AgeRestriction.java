// Custom exception class
class AgeNotValidException extends Exception {
    public AgeNotValidException(String message) {
        super(message);
    }
}
jav
public class AgeRestriction {
    public static void main(String[] args) {
        int age = 16; // Sample Input

        try {
            if (age < 18) {
                throw new AgeNotValidException("Age must be ≥ 18");
            }
            System.out.println("Registration successful");
        } catch (AgeNotValidException e) {
            System.out.println("AgeNotValidException: " + e.getMessage());
        }
    }
}
