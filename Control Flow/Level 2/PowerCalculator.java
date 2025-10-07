import java.util.Scanner;

public class PowerCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the base number: ");
        int number = sc.nextInt();
        
        System.out.print("Enter the exponent: ");
        int power = sc.nextInt();
        
        int r = 1;
        
        for (int i = 1; i <= power; i++) {
            r *= number;
        }
        
        System.out.println("Result: " + result);
        
        
    }
}