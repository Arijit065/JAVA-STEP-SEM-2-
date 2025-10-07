import java.util.Scanner;

public class SumOfNaturalNumbersFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a valid natural number.");
        } else {
            int sumUsingForLoop = 0;
            for (int i = 1; i <= n; i++) {
                sumUsingForLoop += i;
            }

            int sumUsingFormula = n * (n + 1) / 2;

            System.out.println("Sum using for loop: " + sumUsingForLoop);
            System.out.println("Sum using formula: " + sumUsingFormula);

            if (sumUsingForLoop == sumUsingFormula) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("There is a discrepancy in the results.");
            }
        }
    }
}
