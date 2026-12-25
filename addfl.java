import java.util.*;
public class addfl
{
  public static void main(String x[])
  {
    Scanner sc= new Scanner(System.in);
	System.out.println("Enter a 3 digit number:");
	int num=sc.nextInt();
	
	int first=num/100;
	int last= num%10;
	
	int add=first+last;
	
	System.out.printf("Addition of First %d and Last %d: %d",first,last,add);
  }
}