import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    int[] marks = new int[5];

    Student(String name, int rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    // 3. Calculate in separate methods
    int getTotal() {
        int total = 0;
        for (int m : marks) {
            total += m;
        }
        return total;
    }

    double getPercentage() {
        return getTotal() / 5.0;
    }

    char getGrade() {
        double per = getPercentage();
        if (per >= 90) return 'A';
        else if (per >= 75) return 'B';
        else if (per >= 60) return 'C';
        else if (per >= 50) return 'D';
        else if (per >= 40) return 'E';
        else return 'F';
    }
}

public class GradeManager {

    // Safe integer input - text will not crash program
    static int readInt(Scanner sc, String prompt) {
        int num;
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                num = sc.nextInt();
                sc.nextLine(); // consume newline
                return num;
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); // discard invalid token
            }
        }
    }

    // Marks validation 0-100
    static int readMark(Scanner sc, int subjectNo) {
        int mark;
        while (true) {
            mark = readInt(sc, "Enter marks for Subject " + subjectNo + " (0-100): ");
            if (mark >= 0 && mark <= 100) {
                return mark;
            }
            System.out.println("Invalid marks! Marks must be between 0 and 100.");
        }
    }

    static boolean isDuplicate(List<Student> list, int rollNo) {
        for (Student s : list) {
            if (s.rollNo == rollNo) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.println("=== Student Grade Manager ===");
        int n = readInt(sc, "Enter number of students: ");

        // 2. Read students from console
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Student " + (i + 1) + " ---");

            int rollNo;
            while (true) {
                rollNo = readInt(sc, "Enter Roll No: ");
                if (isDuplicate(students, rollNo)) {
                    System.out.println("Duplicate Roll No! This roll number already exists. Enter again.");
                } else {
                    break;
                }
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            if (name.trim().isEmpty()) {
                name = sc.nextLine();
            }

            int[] marks = new int[5];
            for (int j = 0; j < 5; j++) {
                marks[j] = readMark(sc, j + 1);
            }

            students.add(new Student(name, rollNo, marks));
        }

        if (students.isEmpty()) {
            System.out.println("No students entered.");
            return;
        }

        // 4. Print formatted report table
        System.out.println("\n=========== REPORT ===========");
        System.out.printf("%-10s %-15s %-8s %-12s %-6s%n", "Roll No", "Name", "Total", "Percentage", "Grade");
        System.out.println("-----------------------------------------------");

        Student topper = students.get(0);
        for (Student s : students) {
            System.out.printf("%-10d %-15s %-8d %-12.2f %-6c%n",
                    s.rollNo, s.name, s.getTotal(), s.getPercentage(), s.getGrade());
            if (s.getPercentage() > topper.getPercentage()) {
                topper = s;
            }
        }

        System.out.println("\nClass Topper: " + topper.name +
                " (Roll: " + topper.rollNo + ") - " +
                String.format("%.2f", topper.getPercentage()) + "% Grade: " + topper.getGrade());

        // 5. Search by roll number
        System.out.println("\n--- Search Student ---");
        int searchRoll = readInt(sc, "Enter Roll No to search (0 to exit): ");
        while (searchRoll != 0) {
            boolean found = false;
            for (Student s : students) {
                if (s.rollNo == searchRoll) {
                    System.out.println("Found: " + s.name + " | Total: " + s.getTotal() +
                            " | Percentage: " + String.format("%.2f", s.getPercentage()) +
                            " | Grade: " + s.getGrade());
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Student with Roll No " + searchRoll + " not found.");
            }
            searchRoll = readInt(sc, "Enter Roll No to search (0 to exit): ");
        }

        System.out.println("Thank you!");
        sc.close();
    }
}