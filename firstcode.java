import java.util.Scanner; 

public class firstcode
{
   public static void main (String x[])
   {
	 Scanner scanner = new Scanner(System.in);
	   
    	int intValue;
		float floatValue;
		double doubleValue;
		char charValue;
		boolean booleanValue;
		
		System.out.println("Enter a Integer ");
		intValue = scanner.nextInt();
		System.out.println("Enter a Float ");
		floatValue = scanner.nextFloat();
		System.out.println("Enter a Double ");
		doubleValue = scanner.nextDouble();
		System.out.println("Enter a Character ");
		charValue = scanner.next().charAt(0);
		System.out.println("Enter a Boolean ");
		booleanValue = scanner.nextBoolean();
		
		
		System.out.println("Integer = "+intValue);
		System.out.println("Float = "+floatValue);
		System.out.println("Double = "+doubleValue);
		System.out.println("Character = "+charValue);
		System.out.println("Boolean = "+booleanValue);
		
		
       scanner.close();
   }
}