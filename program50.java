import java.util.*;
public class program50
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter 2 numbers");
	int num1=sc.nextInt();
	int num2=sc.nextInt();
	
	int total=Math.abs(num1-num2);
	
	if (total>10)
	{
	  System.out.println("Differencis greater than 10");
	}
	else 
	{
	  System.out.println("Differenc is not greater than 10");
	}
  }
}