import java.util.Scanner;
class numberOfStudents{
	public static void main(String arg[]){
    	Scanner input = new Scanner(System.in);
    	System.out.println("Enter number of Students: ");
    	int numberOfStudents = input.nextInt();
    	int numHS = numberOfStudents*(numberOfStudents-1)/2;
    	System.out.println("Maximum number of handshakes among " + numberOfStudents + " students is " + numHS);
	}
}
