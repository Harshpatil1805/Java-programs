import java.util.*;
public class ASCII
{
  public static void main(String x[])
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter a Charecter:");
	char chare = sc.next().charAt(0);
	
	int ASCII = chare;
	
	System.out.println("Your Charecter Integer value is:"+ASCII);
  }
}