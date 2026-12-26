import java.util.*;
public class program38
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter a year to check whether it is a leap year:");
	int leap=sc.nextInt();
	
	if(leap%400==0 || (leap%4==0 && leap%100!=0))
	{
	  System.out.println("It is a leap year");
	}
	else
	{
	  System.out.println("It is not a leap year");
	}
  }
}