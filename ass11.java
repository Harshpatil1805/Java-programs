import java.util.*;
public class ass11
{
  public static void main(String []args)
  {
	Scanner sc = new Scanner(System.in);
    System.out.println("Enter total Number of Vehicles:");
	int v=sc.nextInt();
	System.out.println("Enter total Number of Wheeles:");
	int w=sc.nextInt();
	
	int fw= (w-2*v)/2;
	int tw=v-fw;	
	System.out.println("Total four wheelers:"+fw);
	System.out.println("Total two wheelers:"+tw);
	
  }
}