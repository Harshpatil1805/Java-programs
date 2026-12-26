import java.util.*;
public class quorem
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter 2 numbers:");
	int num1=sc.nextInt();
	int num2=sc.nextInt();
	
	int quotient = num1/num2;
	int reminder = num1%num2;
	
	System.out.println("Quotient:"+quotient);
	System.out.println("Reminder:"+reminder);
  }
}