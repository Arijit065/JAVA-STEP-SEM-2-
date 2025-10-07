import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter the number of employees: ");
        int n = scanner.nextInt();

        
        double[] s = new double[n];
        int[] y = new int[n];

        
        for (int i = 0; i < n; i++) {
            System.out.print("Enter salary of employee " + (i + 1) );
            s[i] = scanner.nextDouble();
            System.out.print("Enter years of service of employee " + (i + 1) );
            y[i] = scanner.nextInt();
        }

        System.out.println("Bonus Details");
        
        
        for (int i = 0; i < n; i++) {
            if (y[i] > 5) {
                double bonus = s[i] * 0.05;
                System.out.println("Employee " + (i + 1) + " get a bonus of " + bonus);
            } else {
                System.out.println("Employee " + (i + 1) + "got no bonus ");
            }
        }

        
    }
}