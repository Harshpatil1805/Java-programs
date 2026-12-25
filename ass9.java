import java.util.*;
public class ass9
{
  public static void main(String []args)
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter a number to find out the day in a week:");
	int day=sc.nextInt();
	
	switch (day){
	  case 1:
	   System.out.println("Monday");
	  break;
	  case 2:
	   System.out.println("Thousday");
	  break;
	  case 3:
	   System.out.println("Wednesday");
	  break;
	  case 4:
	   System.out.println("Tusday");
	  break;
	  case 5:
	   System.out.println("Frieyday");
	  break;
	  case 6:
	   System.out.println("Sayterday");
	  break;
	  case 7:
	   System.out.println("sunday");
	  break;
	  default:
	   System.out.println("Invalid Days");
	   
	  
	}
  }
}