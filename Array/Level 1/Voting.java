import java.util.Scanner;
class Voting {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
int[] arr = new int[10];
for (int i = 0; i &lt; arr.length; i++) {
System.out.print(&quot;Enter the age of student &quot; + (i + 1) + &quot;: &quot;);
arr[i] = input.nextInt();
}
for (int age : arr) {
if (age &lt; 0) {
System.out.println(&quot;Invalid age entered.&quot;);
} else if (age &gt;= 18) {
System.out.println(&quot;The student with the age &quot; + age + &quot; can vote.&quot;);
} else {
System.out.println(&quot;The student with the age &quot; + age + &quot; cannot vote.&quot;);
}
}
input.close();
}
} 