import java.util.*;
public class gst
{
  public static void main(String x[])
  {
    Scanner scanner = new Scanner(System.in);
	 
	 int rate;
	 int quntity;
	 
	 System.out.println("Enter rate of product: ");
	 rate = scanner.nextInt();
	 System.out.println("Enter quntity of product: ");
	 quntity = scanner.nextInt();
	 
	 int Total = rate*quntity;
	 int GST = Total*18/100;
	 Total = Total+GST;
	 
	 System.out.print("GST: "+Total);
	 
  }
} 