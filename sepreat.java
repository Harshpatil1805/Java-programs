import java.util.*;
public class sepreat
{
  public static void main(String x[])
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter 3 digite number:");
	int num = sc.nextInt();
	
	int num1= num / 100;
	int num2= (num/10)%10;
	int num3= num%10;
	
	int total= num1+num2+num3;
	
	System.out.println("Total:"+total);
  }
}