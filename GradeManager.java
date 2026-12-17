import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Student Grade Manager (starter). Complete every TODO, then delete the TODO
 * comments.
 *
 * Compile: javac GradeManager.java
 * Run: java GradeManager
 * Test: java GradeManager < sample_input.txt (feeds the sample answers to the
 * program)
 */
public class GradeManager {

    static final int SUBJECTS = 5;

    static class Student {
        private final String name;
        private final int rollNumber;
        private final int[] marks;

        Student(String name, int rollNumber, int[] marks) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.marks = marks.clone();
        }

        String getName() {
            return name;
        }

        int getRollNumber() {
            return rollNumber;
        }

        /** Sum of the 5 marks. */
        int total() {
            int sum = 0;

            for (int mark : marks) {
                sum = sum + mark;
            }

            return sum;
        }

        /** Total out of 500, as a percentage (for example 412 -> 82.4). */
        double percentage() {
            return (total() / 500.0) * 100;
        }

        /**
         * A for 90 and above, B for 75 and above, C for 60 and above, D for 40 and
         * above, otherwise F.
         */
        String grade() {
            double p = percentage();

            if (p >= 90) {
                return "A";
            } else if (p >= 75) {
                return "B";
            } else if (p >= 60) {
                return "C";
            } else if (p >= 40) {
                return "D";
            } else {
                return "F";
            }
        }
    }

    /**
     * Asks until the user types a whole number between min and max, then returns
     * it.
     */
    static int readInt(Scanner in, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        List<Student> students = new ArrayList<>();
        int count = readInt(in, "How many students? ", 1, 100);
        for (int i = 1; i <= count; i++) {
            System.out.print("Name of student " + i + ": ");
            String name = in.nextLine().trim();
            int roll = readInt(in, "Roll number: ", 1, 99999);
            int[] marks = new int[SUBJECTS];
            for (int s = 0; s < SUBJECTS; s++) {
                marks[s] = readInt(in, "Marks in subject " + (s + 1) + " (0-100): ", 0, 100);
            }
            students.add(new Student(name, roll, marks));
        }
        // Student Report
        System.out.println("\n========== STUDENT REPORT ==========");

        System.out.printf("%-10s %-25s %-10s %-15s %-10s%n",
                "Roll No", "Name", "Total", "Percentage", "Grade");

        for (Student s : students) {
            System.out.printf("%-10d %-25s %-10d %-15.2f %-10s%n",
                    s.getRollNumber(),
                    s.getName(),
                    s.total(),
                    s.percentage(),
                    s.grade());
        }

        // Find Class Topper
        Student topper = students.get(0);

        for (Student s : students) {
            if (s.total() > topper.total()) {
                topper = s;
            }
        }

        System.out.println("\n========== CLASS TOPPER ==========");
        System.out.println("Name: " + topper.getName());
        System.out.println("Roll Number: " + topper.getRollNumber());
        System.out.println("Total Marks: " + topper.total() + "/500");

        // Search Student
        while (true) {

            int searchRoll = readInt(
                    in,
                    "\nRoll number to search (0 to quit): ",
                    0,
                    99999);

            if (searchRoll == 0) {
                System.out.println("Search ended.");
                break;
            }

            boolean found = false;

            for (Student s : students) {

                if (s.getRollNumber() == searchRoll) {

                    System.out.println("Student Found!");
                    System.out.println("Name: " + s.getName());
                    System.out.println("Roll Number: " + s.getRollNumber());
                    System.out.println("Total: " + s.total());
                    System.out.println("Percentage: " + s.percentage());
                    System.out.println("Grade: " + s.grade());

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("No student with roll number " + searchRoll);
            }
        }
    }
}
