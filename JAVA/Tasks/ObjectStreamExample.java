
import java.io.*;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    int id;
    String name;
    int age;

    Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}

public class ObjectStreamExample {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Charan", 22);

        // Writing object into a file
        try (ObjectOutputStream out =
                new ObjectOutputStream(
                    new FileOutputStream("student.dat"))) {

            out.writeObject(s1);
            System.out.println("Object written successfully.");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // Reading object from a file
        try (ObjectInputStream in =
                new ObjectInputStream(
                    new FileInputStream("student.dat"))) {

            Student s2 = (Student) in.readObject();

            System.out.println("Object read successfully.");
            System.out.println("ID: " + s2.id);
            System.out.println("Name: " + s2.name);
            System.out.println("Age: " + s2.age);

        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
