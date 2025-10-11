import java.util.Scanner;

public class ZaraBonusCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double[] salary = new double[10];
        int[] yearsOfService = new int[10];
        double totalBonus = 0, totalOldSalary = 0, totalNewSalary = 0;

        // Input salary and years of service
        for (int i = 0; i < 10; i++) {
            while (true) {
                System.out.print("Enter salary for employee " + (i + 1) + ": ");
                salary[i] = scanner.nextDouble();
                System.out.print("Enter years of service for employee " + (i + 1) + ": ");
                yearsOfService[i] = scanner.nextInt();

                if (salary[i] > 0 && yearsOfService[i] >= 0) break; // Valid input check
                System.out.println("Invalid input. Please enter positive salary and non-negative years of service.");
            }
        }

        // Calculate bonuses and new salary
        for (int i = 0; i < 10; i++) {
            double bonus = (yearsOfService[i] > 5) ? salary[i] * 0.05 : salary[i] * 0.02;
            double newSalary = salary[i] + bonus;
            totalBonus += bonus;
            totalOldSalary += salary[i];
            totalNewSalary += newSalary;
        }

        // Output total calculations
        System.out.println("\nTotal Bonus Payout: " + totalBonus);
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total New Salary: " + totalNewSalary);

        scanner.close();
    }
}
