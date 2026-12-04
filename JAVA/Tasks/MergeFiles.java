
import java.io.*;

public class MergeFiles {
    public static void main(String[] args) {
        try (
            FileInputStream input1 = new FileInputStream("file1.txt");
            FileInputStream input2 = new FileInputStream("file2.txt");
            FileOutputStream output = new FileOutputStream("output.txt")
        ) {
            int data;

            // Read from first file and write to output
            while ((data = input1.read()) != -1) {
                output.write(data);
            }

            // Read from second file and write to output
            while ((data = input2.read()) != -1) {
                output.write(data);
            }

            System.out.println("Files merged successfully.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
