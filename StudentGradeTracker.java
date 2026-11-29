
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    ArrayList<Integer> marks;

    Student(String name, ArrayList<Integer> marks) {
        this.name = name;
        this.marks = marks;
    }

    double getAverage() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return (double) total / marks.size();
    }

    int getHighest() {
        int highest = marks.get(0);
        for (int mark : marks) {
            if (mark > highest) {
                highest = mark;
            }
        }
        return highest;
    }

    int getLowest() {
        int lowest = marks.get(0);
        for (int mark : marks) {
            if (mark < lowest) {
                lowest = mark;
            }
        }
        return lowest;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Student Report");
            System.out.println("3. Display Highest and Lowest Scores");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    ArrayList<Integer> marks = new ArrayList<>();

                    System.out.print("Enter number of subjects: ");
                    int subjects = sc.nextInt();

                    if (subjects <= 0) {
                        System.out.println("Number of subjects must be positive.");
                        break;
                    }

                    for (int i = 1; i <= subjects; i++) {
                        System.out.print("Enter mark for subject " + i + ": ");
                        int mark = sc.nextInt();

                        if (mark < 0 || mark > 100) {
                            System.out.println("Invalid mark! Enter between 0 and 100.");
                            i--;
                        } else {
                            marks.add(mark);
                        }
                    }

                    students.add(new Student(name, marks));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student records available.");
                        break;
                    }

                    System.out.println("\n===== STUDENT REPORT =====");

                    for (Student s : students) {
                        System.out.println("\nName: " + s.name);
                        System.out.println("Marks: " + s.marks);
                        System.out.printf("Average: %.2f%n", s.getAverage());
                        System.out.println("Highest Mark: " + s.getHighest());
                        System.out.println("Lowest Mark: " + s.getLowest());
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No student records available.");
                        break;
                    }

                    int overallHighest = Integer.MIN_VALUE;
                    int overallLowest = Integer.MAX_VALUE;

                    for (Student s : students) {
                        overallHighest = Math.max(overallHighest, s.getHighest());
                        overallLowest = Math.min(overallLowest, s.getLowest());
                    }

                    System.out.println("Overall Highest Score: " + overallHighest);
                    System.out.println("Overall Lowest Score: " + overallLowest);
                    break;

                case 4:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
