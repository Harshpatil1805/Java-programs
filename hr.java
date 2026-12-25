import java.util.*;
public class hr
{
  public static void main(String x[])
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter Secends so we can convert them into hr,min,sec:");
	int sec = sc.nextInt();
	
	int hr=sec/3600;
	int rsec=sec%3600;
	int min=rsec/60;
	int seca=rsec%60;
	
	System.out.println("Hours:"+hr);
	System.out.println("Minites:"+min);
	System.out.println("Secends:"+seca);
	
  }
}