import java.util.Scanner;

public class Factors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		int n,i;
		System.out.println("Enter the integer");
		n=sc.nextInt();
		System.out.println("The factors are:");
		for(i=1;i<n;i++);{
		if(n%i == 0)
		System.out.println(i);
		}
		}
		