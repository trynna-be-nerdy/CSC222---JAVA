package classPackage;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;

/* StudentsAndUniversities class implementation */
public class StudentsAndUniversities {

    private static final String STUDENT_INPUT = "StudentFile.txt";
    private static final String UNIVERSITY_INPUT = "Universities9.txt";
    private static final String REPORT_OUTPUT = "UniversityReport.txt";
    private static final String STUDENT_OBJECT_FILE = "Students.dat";
    private static final String UNIVERSITY_OBJECT_FILE = "Universities.dat";

    private static final int STUDENT_FIELDS = 17;
    private static final int UNIVERSITY_FIELDS = 21;

    public static void main(String[] args) {
        String studentFile = args.length > 0 ? args[0] : STUDENT_INPUT;
        String universityFile = args.length > 1 ? args[1] : UNIVERSITY_INPUT;

        try {
            ArrayList<Student> students = readStudents(studentFile);
            ArrayList<University> universities = readUniversities(universityFile);
            System.out.println("Read " + students.size() + " student records and "
                    + universities.size() + " university records.");

            bubbleSort(students);
            bubbleSort(universities);
            students = removeDuplicates(students);
            universities = removeDuplicates(universities);
            System.out.println("After removing duplicates: " + students.size()
                    + " students, " + universities.size() + " universities.");

            ArrayList<Student> unmatched = findUnmatchedStudents(students, universities);

            try (PrintWriter out = new PrintWriter(new FileWriter(REPORT_OUTPUT))) {
                UniversityReport report = new UniversityReport(out);
                report.printAll(universities, students);
                report.printUnmatched(unmatched);
            }
            System.out.println("Report written to " + REPORT_OUTPUT);
            if (!unmatched.isEmpty()) {
                System.out.println(unmatched.size() + " student(s) list a university that is"
                        + " not in " + universityFile + "; they are listed at the end of the"
                        + " report.");
            }

            saveObjects(students, STUDENT_OBJECT_FILE);
            saveObjects(universities, UNIVERSITY_OBJECT_FILE);
            System.out.println("Student objects saved to " + STUDENT_OBJECT_FILE);
            System.out.println("University objects saved to " + UNIVERSITY_OBJECT_FILE);

        } catch (FileNotFoundException e) {
            System.out.println("Could not find file: " + e.getMessage());
            System.out.println("Make sure the input files are in the project folder.");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    private static ArrayList<Student> readStudents(String fileName) throws IOException {
        ArrayList<Student> students = new ArrayList<Student>();
        try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 0;
            while ((line = in.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty() || isRecordCount(line)) {
                    continue;
                }
                String[] f = line.split(",", -1);
                if (f.length != STUDENT_FIELDS) {
                    System.out.println("Skipping student line " + lineNumber
                            + ": expected " + STUDENT_FIELDS + " fields, found " + f.length);
                    continue;
                }
                try {
                    Name name = new Name(f[0].trim(), f[1].trim(), f[2].trim());
                    students.add(new Student(name,
                            Integer.parseInt(f[3].trim()),   // age
                            f[4].trim().charAt(0),           // gender
                            f[5].trim(),                     // street
                            f[6].trim(),                     // city
                            f[7].trim(),                     // state
                            f[8].trim(),                     // zip
                            f[9].trim(),                     // phone
                            f[11].trim(),                    // student ID
                            f[10].trim(),                    // university
                            Integer.parseInt(f[12].trim()),  // credits
                            isYes(f[13]),                    // instate
                            isYes(f[14]),                    // health plan
                            f[15].trim().charAt(0),          // food plan
                            isYes(f[16])));                  // late fees
                } catch (RuntimeException e) {
                    System.out.println("Skipping student line " + lineNumber + ": bad data");
                }
            }
        }
        return students;
    }

    private static ArrayList<University> readUniversities(String fileName) throws IOException {
        ArrayList<University> universities = new ArrayList<University>();
        try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 0;
            while ((line = in.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty() || isRecordCount(line)) {
                    continue;
                }
                String[] f = line.split(",", -1);
                if (f.length != UNIVERSITY_FIELDS) {
                    System.out.println("Skipping university line " + lineNumber
                            + ": expected " + UNIVERSITY_FIELDS + " fields, found " + f.length);
                    continue;
                }
                try {
                    double[] r = new double[UNIVERSITY_FIELDS - 6];
                    for (int i = 0; i < r.length; i++) {
                        r[i] = Double.parseDouble(f[i + 6].trim());
                    }
                    universities.add(new University(f[0].trim(), f[1].trim(), f[2].trim(),
                            f[3].trim(), f[4].trim(), f[5].trim(),
                            r[0], r[1], r[2],      // instate tuition tiers
                            r[3], r[4], r[5],      // out of state tuition tiers
                            r[6], r[7], r[8],      // meal plans A, B, C
                            r[9], r[10], r[11],    // health care tiers
                            r[12], r[13], r[14])); // late fee rate, incidental rate, max
                } catch (RuntimeException e) {
                    System.out.println("Skipping university line " + lineNumber
                            + ": bad data");
                }
            }
        }
        return universities;
    }

    // Returns true for the record count on the first line, so it gets skipped.
    private static boolean isRecordCount(String line) {
        return line.matches("\\d+");
    }

    private static boolean isYes(String field) {
        return field.trim().equalsIgnoreCase("Y");
    }

    // Bubble sort from the handout, using compareTo() > 0 to swap.
    // Stops early if a pass makes no swaps.
    public static <T extends Comparable<? super T>> void bubbleSort(ArrayList<T> list) {
        for (int pass = list.size() - 1; pass > 0; pass--) {
            boolean elementsSwapped = false;
            for (int index = 0; index < pass; index++) {
                if (list.get(index).compareTo(list.get(index + 1)) > 0) {
                    T tempValue = list.get(index);
                    list.set(index, list.get(index + 1));
                    list.set(index + 1, tempValue);
                    elementsSwapped = true;
                }
            }
            if (!elementsSwapped) {
                break;
            }
        }
    }

    // Returns a new list with only the first copy of each object. contains() uses equals().
    public static <T> ArrayList<T> removeDuplicates(ArrayList<T> list) {
        ArrayList<T> unique = new ArrayList<T>();
        for (T item : list) {
            if (!unique.contains(item)) {
                unique.add(item);
            }
        }
        return unique;
    }

    private static ArrayList<Student> findUnmatchedStudents(ArrayList<Student> students,
            ArrayList<University> universities) {
        ArrayList<Student> unmatched = new ArrayList<Student>();
        for (Student s : students) {
            boolean found = false;
            for (University u : universities) {
                if (u.getUniversityName().equalsIgnoreCase(s.getUniversityName())) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                unmatched.add(s);
            }
        }
        return unmatched;
    }

    // Writes the objects one at a time. ObjectFileReader reads them back.
    private static <T> void saveObjects(ArrayList<T> list, String fileName) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            for (T item : list) {
                out.writeObject(item);
            }
        }
    }
}
