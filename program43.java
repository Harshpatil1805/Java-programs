import java.util.*;
public class program43
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter 2 numbers:");
	int num1=sc.nextInt();
	int num2=sc.nextInt();
	
	if(num1==num2)
	{
	  System.out.println("Equal value");
	}
	else
	{
	  System.out.println("It is not a equal value");
	}
  }
}