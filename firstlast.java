import java.util.*;
public class firstlast
{
  public static void main(String x[])
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter 3 Digit Number to get its first and last number:");
	int num=sc.nextInt();
	
	int first = num/100;
	int last = num%10;
	
	System.out.println("First:"+first+" "+"Last"+last);
  }
}