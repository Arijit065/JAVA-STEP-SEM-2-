import java.util.Scanner;

public class LargestAndSecondLarges1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int maxDigit = 10, index = 0;
        int[] digits = new int[maxDigit];

        // Extract digits and store in array
        while (number > 0) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];
                System.arraycopy(digits, 0, temp, 0, digits.length);
                digits = temp;
            }
            digits[index++] = number % 10;
            number /= 10;
        }

        // Find the largest and second largest digits
        int largest = -1, secondLargest = -1;
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        // Output the result
        System.out.println("The largest digit is: " + largest);
        System.out.println(secondLargest != -1 ? "The second largest digit is: " + secondLargest : "No second largest digit.");

        scanner.close();
    }
}
