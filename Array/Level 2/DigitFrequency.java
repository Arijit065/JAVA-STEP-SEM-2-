import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take user input for the number
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Count the number of digits in the number
        int count = 0, temp = number;
        while (temp > 0) {
            temp /= 10;
            count++;
        }

        // Create an array to store the digits
        int[] digits = new int[count];
        temp = number;

        // Store the digits in the digits array
        for (int i = 0; i < count; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }

        // Create a frequency array to count occurrences of each digit
        int[] frequency = new int[10];  // Array to store frequency of digits 0 to 9

        // Calculate the frequency of each digit
        for (int i = 0; i < count; i++) {
            frequency[digits[i]]++;
        }

        // Display the frequency of each digit
        System.out.println("Frequency of each digit in the number:");
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println(i + ": " + frequency[i]);
            }
        }

        scanner.close();
    }
}
