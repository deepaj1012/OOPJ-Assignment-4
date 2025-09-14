import java.io.*;

public class StudentList {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("student_list.txt"); // Simulated file
            BufferedReader br = new BufferedReader(fr);
            System.out.println(br.readLine());
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
}
