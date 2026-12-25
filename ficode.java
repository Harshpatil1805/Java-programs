import java.util.Scanner;
public class ficode
{
	public static void main(String x[])
	{
		Scanner scanner = new Scanner(System.in);
		
		int value;
		
		System.out.println("Enter a Centimieter: ");
		value = scanner.nextInt();
		
		double Meters = value / 100;
		double Kilometers = value / 100000;
		
		System.out.printf("Meter %.2f\n: ",Meters);
		System.out.printf("Kilometers %6f\n: ",Kilometers);
		
		scanner.close();
	}
}