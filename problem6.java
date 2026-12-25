import java.util.*;
public class problem6
{
  public static void main(String [] args)
  {
    int xx = 100; //capacity of the course
	int yy = 50;  //Student already register
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter how many peopel wants to join the course:");
	int a = sc.nextInt();
	
	int b=a+yy;
	
	System.out.println(b>100 ? "NO":"YES");
	
	
  }
}