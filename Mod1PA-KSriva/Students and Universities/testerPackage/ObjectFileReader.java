package testerPackage;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

/* ObjectFileReader class implementation */
public class ObjectFileReader {

    public static void main(String[] args) {
        System.out.println("===== Universities.dat =====");
        int universities = readAndPrint("Universities.dat");
        System.out.println(universities + " university objects read.");
        System.out.println();

        System.out.println("===== Students.dat =====");
        int students = readAndPrint("Students.dat");
        System.out.println(students + " student objects read.");
    }

    private static int readAndPrint(String fileName) {
        int count = 0;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            while (true) {
                Object obj = in.readObject();
                System.out.println(obj);
                count++;
            }
        } catch (EOFException e) {
            // End of file, done reading.
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading " + fileName + ": " + e.getMessage());
        }
        return count;
    }
}
