import java.util.*;
public class cube
{
  public static void main(String x[])
  {
    Scanner sc = new Scanner (System.in);
	System.out.println("Enter a Number for cube of that number:");
	int num = sc.nextInt();
	
	int cube  = num*num*num;
	
	System.out.println("Cube of that number:"+cube);
	
  }
}