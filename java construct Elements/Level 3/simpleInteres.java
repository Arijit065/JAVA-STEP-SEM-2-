import java.util.Scanner;
 class simpleInteres {
	public static void main(String[] args) {
    	Scanner input = new Scanner(System.in);
    	System.out.print("Enter Principal, Rate and Time: ");
    	double principal = input.nextDouble();
    	double rate = input.nextDouble();
    	double time = input.nextDouble();
    	double simpleInterest = (principal*rate*time)/100;
    	System.out.println("The Simple Interest is " + simpleInterest + " for Principal " + principal + " Rate of Interest " + rate + " and Time " + time);
    	input.close();
	}
}
