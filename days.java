import java.util.*;
public class days
{
  public static void main(String x[])
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter days:");
	int days = sc.nextInt();
	
	int years = days/365;
     days = days - ( years*365);
	int months = days / 30;
	 days = days - (months*30);
	int weeks = days / 7;
	 days = days - (weeks*7);
	
	System.out.println("Years:"+years);
	System.out.println("Months:"+months);
	System.out.println("Weeks:"+weeks);
	System.out.println("Days:"+days);
  }
}