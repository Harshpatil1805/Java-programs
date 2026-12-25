import java.util.*;
public class ass3
{
  public static void main(String []args)
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter 3 sides of tringel:");
	int side1=sc.nextInt();
	int side2=sc.nextInt();
	int side3=sc.nextInt();
	
	if(side1==side2 && side2==side3)
	{
	  System.out.println("It is a Equilateral tringel");
	}
	else if(side1==side2 || side1==side3 || side2==side3)
	{
	  System.out.println("It is a Isosceles Tringel");
	}
	else {
	  System.out.println("It is a Scelean Tringel");
	}
  }
}