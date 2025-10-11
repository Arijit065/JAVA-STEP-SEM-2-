import java.util.Scanner;

public class LargestAndSecondLargest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Take user input
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        // Array to store digits
        int[] digits = new int[10];
        int index = 0;
        // Extract digits and store them in the array
        while (number > 0) {
            digits[index++] = number % 10;
            number /= 10;
        }
        // Initialize largest and second largest
        int largest = -1, secondLargest = -1;
        // Find largest and second largest
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }
        // Output results
        System.out.println("The largest digit is: " + largest);
        if (secondLargest != -1) {
            System.out.println("The second largest digit is: " + secondLargest);
        } else {
            System.out.println("No second largest digit.");
        }

        scanner.close();
    }
}
