import java.util.Scanner;
class Temperature{
   public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	System.out.print("Enter the Temperature in Fahrenheit : ");
	double fahrenheit  = input.nextDouble();
	double  celsiusResult = (fahrenheit-32.0)*5.0/9.0;
	System.out.printf(" The "+fahrenheit+" fahrenheit  is "+celsiusResult+" celsius");
	input.close();
         	}
   	}
