import java.util.Scanner;
class Main{
public static void main(String arg[]){
Scanner input = new Scanner(System.in);
System.out.print("Enter weight in Pounds:");
float weight = input.nextFloat();
float weightkg = weight/2.2f;
System.out.println("The weight of the person in pound is "+weight+" and in kg is "+weightkg);
input.close();
}
}   
