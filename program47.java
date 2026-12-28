import java.util.*;
public class program47
{
  public static void main(String []args)
  {
    Scanner sc= new Scanner(System.in);
	System.out.println("Enter 3 numbers");
	int num1=sc.nextInt();
	int num2=sc.nextInt();
	int num3=sc.nextInt();
	
	if (num1<num2 && num1<num3)
	{
	  System.out.println("Minimum:"+num1);
	}
	else if(num2<num1 && num2<num3)
	{
	   System.out.println("Minimum:"+num2);
	}
	else if(num3<num1 && num3<num2)
	{
	   System.out.println("Minimum:"+num3);
	}
	else
	{
	  System.out.println("Every number is equal");
	}
  }
}