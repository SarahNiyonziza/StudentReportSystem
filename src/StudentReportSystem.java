//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.*;
import java.util.Scanner;

public class StudentReportSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fileName = "students.txt";

        try {
            // 1. Input student details
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();

            System.out.print("Enter roll number: ");
            String rollNumber = scanner.nextLine();

            System.out.print("Enter marks: ");
            String marks = scanner.nextLine();

            // 2. Save details using BufferedWriter
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true));
            writer.write("Name: " + name + ", Roll No: " + rollNumber + ", Marks: " + marks);
            writer.newLine();
            writer.close();
            System.out.println("\nStudent details saved successfully!\n");

            // 3. Read details using BufferedReader
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;
            System.out.println("Student Records:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();

        } catch (IOException e) {
            System.out.println(" Error handling file: " + e.getMessage());
        } catch (Exception e) {
            System.out.println(" Invalid input: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
