import java.util.*;
public class program41
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter 3 value to check which value is greater:");
	int num1=sc.nextInt();
	int num2=sc.nextInt();
	int num3=sc.nextInt();
	
	if(num1>num2 && num1>num3)
	{
	   System.out.println("Greater Number:"+num1);
	}
	else if(num2>num1 && num2>num3)
	{
	  System.out.println("Greater Number:"+num2);
	}
	else if (num1==0 && num2==0 && num3==0)
	{
	  System.out.println("Every number is 0");
	}
	else if(num1==num2 && num2==num3 && num1==num3)
	{
	  System.out.println("Every number is equal");
	}
	else 
	{
	  System.out.println("Greater Number:"+num3);
	}
	
  }
}