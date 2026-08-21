import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Student name
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        // Array to store marks
        int[] marks = new int[5];

        // Input marks
        System.out.println("\nEnter marks for 5 subjects:");

        for (int i = 0; i < 5; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();

            // Validate marks
            while (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Please enter marks between 0 and 100.");
                System.out.print("Subject " + (i + 1) + ": ");
                marks[i] = sc.nextInt();
            }
        }

        // Calculate sum, highest and lowest
        int sum = 0;
        int highest = marks[0];
        int lowest = marks[0];

        for (int i = 0; i < 5; i++) {

            sum = sum + marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        // Calculate average
        double average = (double) sum / marks.length;

        // Calculate grade
        String grade;

        if (average >= 90) {
            grade = "A";
        } else if (average >= 80) {
            grade = "B";
        } else if (average >= 70) {
            grade = "C";
        } else if (average >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }

        // Final Student Report
        System.out.println("\n================================");
        System.out.println("       STUDENT GRADE REPORT");
        System.out.println("================================");

        System.out.println("Student Name : " + name);

        System.out.println("\nSubject Marks:");

        for (int i = 0; i < 5; i++) {
            System.out.println("Subject " + (i + 1) + " : " + marks[i]);
        }

        System.out.println("\nTotal Marks  : " + sum);
        System.out.println("Average      : " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks : " + lowest);
        System.out.println("Grade        : " + grade);

        System.out.println("================================");
        System.out.println("       Report Generated!");
        System.out.println("================================");

        sc.close();
    }
}
