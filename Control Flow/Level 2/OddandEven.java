import java.util.Scanner;

public class OddandEven {
    public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n,i;
	System.out.println("Enter the integer");
	n=sc.nextInt();
	for(i=1;i<n;i++){
	if(i%2 != 0){
	System.out.println("The number is odd" +i);}
	else {
	System.out.println("The number is even" +i);}
	}
	}
}
	
	
	
	
	