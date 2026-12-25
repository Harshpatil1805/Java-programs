import java.util.*;
public class sinterest
{
  public static void main(String x[])
  {
    Scanner scanner = new Scanner(System.in);
	System.out.println("Enter Principal and Rate and Time:");
	int pri = scanner.nextInt();
	int rate = scanner.nextInt();
	int time = scanner.nextInt();
	
	int SI = (pri*rate*time)/100;
	System.out.println("Simple Interest:"+SI);
	
  }
}