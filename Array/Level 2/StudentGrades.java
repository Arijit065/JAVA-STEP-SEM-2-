import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Number of students
        System.out.print("Enter the number of students: ");
        int numStudents = scanner.nextInt();

        // Create a 2D array to store marks of Physics, Chemistry, and Maths for each student
        int[][] marks = new int[numStudents][3]; // 3 subjects for each student

        // Input marks for each student
        for (int i = 0; i < numStudents; i++) {
            System.out.println("Enter marks for student " + (i + 1));
            System.out.print("Physics: ");
            marks[i][0] = scanner.nextInt(); // Physics marks
            System.out.print("Chemistry: ");
            marks[i][1] = scanner.nextInt(); // Chemistry marks
            System.out.print("Maths: ");
            marks[i][2] = scanner.nextInt(); // Maths marks
        }

        // Calculate percentage and grade for each student
        for (int i = 0; i < numStudents; i++) {
            int totalMarks = 0;
            for (int j = 0; j < 3; j++) {
                totalMarks += marks[i][j]; // Sum up marks for the 3 subjects
            }

            // Calculate percentage
            double percentage = (totalMarks / 3.0);

            // Determine grade based on percentage
            String grade;
            if (percentage >= 90) {
                grade = "A";
            } else if (percentage >= 80) {
                grade = "B";
            } else if (percentage >= 70) {
                grade = "C";
            } else if (percentage >= 60) {
                grade = "D";
            } else {
                grade = "F";
            }

            // Display the results
            System.out.println("\nStudent " + (i + 1) + " - Percentage: " + percentage + "%, Grade: " + grade);
        }

        scanner.close();
    }
}
