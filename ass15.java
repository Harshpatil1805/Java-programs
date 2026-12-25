import java.util.*;
public class ass15
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter total days in years:");
	int day=sc.nextInt();
	
	if(day%4==0 && day%100==0 && day%400==0){
	 System.out.println("It is a leap year");
	}
	else if (day%4==0 && day%100!=0{
	  System.out.println("It is a leap year");
	}
	else {
	  System.out.println("It is not a leap year");
	}
  }
}