import java.util.Scanner;
class celsius{
   public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	System.out.print("Enter the Temperature in Celsius: ");
	double celsius = input.nextDouble();
	double resulfarenheit =  celsius*9.0/5.0+32.0;
	System.out.printf(" The "+celsius+" celsius is "+resulfarenheit+" fahrenheit");
	input.close();
         	}
   	}