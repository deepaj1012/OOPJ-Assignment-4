public class MarksValidation {
    public static void validateMarks(int marks) throws Exception {
        if (marks < 0 || marks > 100) {
            throw new Exception("Invalid marks");
        }
        System.out.println("Valid marks: " + marks);
    }

    public static void main(String[] args) {
        try {
            validateMarks(-5); // Sample Input
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
