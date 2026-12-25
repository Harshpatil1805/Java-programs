import java.util.*;
public class tringel
{
  public static void main(String x[])
  {
    Scanner scanner = new Scanner(System.in);

     int Angel1;
     int Angel2;

      System.out.println("Enter Angel of an Tringel:");
      Angel1 = scanner.nextInt();
	  System.out.println("Enter Another Angel of an Tringel:");
      Angel2 = scanner.nextInt();
	  
	  int Tringel = 180-(Angel1+Angel2);
	  
	  System.out.println("Tringel: "+Tringel);
	  
  }
}