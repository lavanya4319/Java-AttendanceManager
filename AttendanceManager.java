import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class AttendanceManager {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // Adding sample student data
        studentList.add(new Student("101", "Padala Lavanya"));
        studentList.add(new Student("102", "Rahul Sharma"));
        studentList.add(new Student("103", "Sneha Reddy"));

        System.out.println("=== SYSTEM RUNNING: Mark Daily Attendance ===");
        
        // Loop through students to take attendance
        for (Student student : studentList) {
            System.out.print("Is " + student.getName() + " (ID: " + student.getId() + ") present? (Y/N): ");
            String input = scanner.nextLine().trim().toUpperCase();
            
            if (input.equals("Y")) {
                student.setPresent(true);
            }
        }

        // Export data to a text file (Demonstrates File I/O)
        try (FileWriter writer = new FileWriter("attendance_report.txt")) {
            writer.write("--- ATTENDANCE REPORT ---\n");
            for (Student student : studentList) {
                String status = student.isPresent() ? "PRESENT" : "ABSENT";
                writer.write("ID: " + student.getId() + " | Name: " + student.getName() + " | Status: " + status + "\n");
            }
            System.out.println("\n✅ Success! Attendance report saved to 'attendance_report.txt'.");
        } catch (IOException e) {
            System.out.println("An error occurred while saving the file.");
        }

        scanner.close();
    }
}