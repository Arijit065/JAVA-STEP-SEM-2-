import java.util.Scanner;
class divide {
   public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	System.out.print("Enter number of Chocolates and number of children :");
	int numberOfchocolates  = input.nextInt();
	int numberOfChildren  = input.nextInt();
	int quotient = numberOfchocolates/numberOfChildren ;
	int remainder = numberOfchocolates%numberOfChildren ;
	System.out.printf(" The number of chocolates each child gets is "+ quotient+" and the number of remaining chocolates are "+remainder);
	input.close();
         	}
   	}
