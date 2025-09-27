import java.util.Scanner;
class Main{
   public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	System.out.print("Enter length of 3 sides in m: ");
	int side1  = input.nextInt();
	int side2  = input.nextInt();
	int side3  = input.nextInt4 ();
	int perimeter= side1+side2+side3;
	int distance = 5000;
	int rounds = distance/perimeter;
	System.out.printf("The total number of rounds the athlete will run is "+ rounds+" to complete 5 km");
	input.close();
         	}
   	}
 
