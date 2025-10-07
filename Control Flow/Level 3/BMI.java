import java.util.Scanner;

public class BMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		double w,h,bmi;
		System.out.print("Enter height and weight ");
        w = sc.nextDouble();
		h = sc.nextDouble();
		h=h/100;
		bmi=w/(h*h);
		if(bmi >= 40)
		System.out.print("Obese ");
		else if(bmi > 25 && bmi < 39.9)
		System.out.print("Overweight ");
		else if( bmi > 18.5 && bmi < 24.9)
		System.out.print("Normal ");
		else
		System.out.print("Underweight ");
		}
		}
		