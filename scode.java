import java.util.*;
public class scode
{
   public static void main(String x[])
   {
	   Scanner scanner = new Scanner(System.in);
	   
	   int Fara;
	   
	   System.out.println("Enter Fahernheit: ");
	   Fara = scanner.nextInt();
	   
	   float celsius =((Fara - 32) * 5 / 9);

       System.out.print("celsius "+celsius);	   
	   
	   
   }
}