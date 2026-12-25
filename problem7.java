import java.util.*;
public class problem7
{
  public static void main(String [] args)
  {
    int x = 170;
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter your IQ:");
	int y = sc.nextInt();
	
	int z= y+7;
	
	System.out.println(x>z ? "NO":"YES");
  }
}