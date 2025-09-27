import java.util.Scanner;
public class Calculator{
public static void main(String[]args){
Scannner sc=new Scanner(System.in);
double a,b,s,m,d,diff;
System.out.println("Enter 2 floating numbers");
a=sc.nextDouble();
b=sc.nextDouble();
s=a+b;
m=a*b;
d=a/b;
System.out.println("The sum is = " +s);
System.out.println("The multiplication is = " +m);
System.out.println("The division is = " +d);
System.out.println("The difference is = " +diff);
}
}