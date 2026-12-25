import java.util.Scanner;
public class tcode
{
  public static void main(String x[])
  {
     Scanner scanner = new Scanner(System.in);
	 
	 int value1;
	 int value2;
	 
	 System.out.println("Enter a Length of an Rectangle: ");
	 value1 = scanner.nextInt();
	 System.out.println("Enter a Breadth of an Rectangle: ");
	 value2 = scanner.nextInt();
	 
	 int Area = value1*value2;
	 
	 System.out.println("Area of Rectangle is: "+Area);
	 
	 scanner.close();
	 
  }
}