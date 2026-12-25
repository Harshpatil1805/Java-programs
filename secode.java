import java.util.*;
public class secode
{
	public static void main(String x[])
	{
		Scanner scanner = new Scanner(System.in);
		
		double celsius;
		
		System.out.println("Enter Celsius: ");
		celsius = scanner.nextInt();
		
		double fahernheit =((celsius * 5 / 9) + 32);
		
		System.out.printf("Fahernheit : %.2f\n"+fahernheit);
	}
}