import java.util.*;
public class program33
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter sides to check if trangel is equilateral,isosceles or scalene:");
	int equi=sc.nextInt();
	int iso=sc.nextInt();
	int scal=sc.nextInt();
	
	if (equi==iso && iso==scal)
	{
	   System.out.println("Equilateral Trangel");
	}
	else if (equi==iso || equi==scal || iso==scal)
	{
	  System.out.println("Isosceles Trangel");
	}
	else
	{
	  System.out.println("Scalene Trangel");
	}
  }
}