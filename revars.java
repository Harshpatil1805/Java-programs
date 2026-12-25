import java.util.*;
public class revars
{
  public static void main(String x[])
  {
     Scanner sc = new Scanner(System.in);
	 System.out.println("Enter 3 numbers to revars that numbers:");
	 int num= sc.nextInt();
	 
	 int num1=num%10;
	 int num2=(num/10)%10;
	 int num3=num/100;
	 
	 System.out.println("Revars:"+num1+num2+num3);
  }
}