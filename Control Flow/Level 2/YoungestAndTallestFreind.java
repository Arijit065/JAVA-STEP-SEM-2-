import java.util.Scanner;

public class YoungestAndTallestFriend {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.print("Enter age of Amar: ");
        int ageAmar = scanner.nextInt();
        System.out.print("Enter age of Akbar: ");
        int ageAkbar = scanner.nextInt();
        System.out.print("Enter age of Anthony: ");
        int ageAnthony = scanner.nextInt();
        
        
        System.out.print("Enter height of Amar (in cm): ");
        int heightAmar = scanner.nextInt();
        System.out.print("Enter height of Akbar (in cm): ");
        int heightAkbar = scanner.nextInt();
        System.out.print("Enter height of Anthony (in cm): ");
        int heightAnthony = scanner.nextInt();
        
        
        int youngestAge = ageAmar;
        String youngestFriend = "Amar";
        
        if (ageAkbar < youngestAge) {
            youngestAge = ageAkbar;
            youngestFriend = "Akbar";
        }
        if (ageAnthony < youngestAge) {
            youngestAge = ageAnthony;
            youngestFriend = "Anthony";
        }
        
        
        int tallestHeight = heightAmar;
        String tallestFriend = "Amar";
        
        if (heightAkbar > tallestHeight) {
            tallestHeight = heightAkbar;
            tallestFriend = "Akbar";
        }
        if (heightAnthony > tallestHeight) {
            tallestHeight = heightAnthony;
            tallestFriend = "Anthony";
        }
        
        
        System.out.println("The youngest friend is: " + youngestFriend);
        System.out.println("The tallest friend is: " + tallestFriend);
        
        scanner.close();
    }
}
