import java.util.Scanner;

public class BMICalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input for number of persons
        System.out.print("Enter the number of persons: ");
        int n = sc.nextInt();

        // Loop through each person
        for (int i = 0; i < n; i++) {
            // Input weight and height for each person
            System.out.print("Enter height (in meters) for person " + (i + 1) + ": ");
            double height = sc.nextDouble();
            System.out.print("Enter weight (in kilograms) for person " + (i + 1) + ": ");
            double weight = sc.nextDouble();

            // Calculate BMI
            double bmi = weight / (height * height);

            // Determine weight status
            String status;
            if (bmi < 18.5) {
                status = "Underweight";
            } else if (bmi < 24.9) {
                status = "Normal weight";
            } else if (bmi < 29.9) {
                status = "Overweight";
            } else {
                status = "Obesity";
            }

            // Display the result
            System.out.printf("Person %d: Height = %.2f m, Weight = %.2f kg, BMI = %.2f, Status = %s\n", 
                              i + 1, height, weight, bmi, status);
        }

        sc.close();
    }
}
