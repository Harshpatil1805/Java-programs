import java.util.Scanner;
public class fcode
{
	public static void main(String x[])
	{
		Scanner scanner = new Scanner(System.in);
		
		int Redius;
		
		System.out.println("Enter a Redius of a circle: ");
		Redius = scanner.nextInt();
		
		int Dimension = 2 * Redius;
		double Area = 3.14 * Redius * Redius;
		double Circumference = 2 * 3.14 * Redius;
		
		System.out.println("Dimension of Circle is: "+Dimension);
		System.out.println("Area of Circle is: "+Area);
		System.out.println("Circumference of Circle is: "+Circumference);
		
		scanner.close();
	}
}