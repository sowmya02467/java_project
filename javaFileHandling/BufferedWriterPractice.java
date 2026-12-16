
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

class BufferedWriterPractice {

    public static void main(String[] args) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("employee.txt"))) {

            writer.write("Employee Name: Sowmya");
            writer.newLine();

            writer.write("Role: Backend Developer");
            writer.newLine();

            writer.write("Skills: Java, Node.js");

            System.out.println("Data written successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
