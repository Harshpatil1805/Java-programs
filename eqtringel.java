import java.util.*;
public class eqtringel
{
   public static void main(String x[])
   {
     Scanner scanner = new Scanner(System.in);
	  System.out.println("Enter side of tringels:");
	  int side= scanner.nextInt();
	  
	  double area= (Math.sqrt(3) / 4) * side*side;
	  
	  System.out.print("Area: "+area);
   }
}