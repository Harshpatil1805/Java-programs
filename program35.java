import java.util.*;
public class program35
{
  public static void main(String []args)
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter a number:");
	int num=sc.nextInt();
	
	if(num%5==0 && num%11==0)
	{
	  System.out.println("Divisibal by 5 and 11");
	}
	else 
	{
	 System.out.println("Can't dividibal by 5 and 11");
	}
  }
}