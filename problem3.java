import java.util.*;
public class problem3
{
  public static void main(String []args)
  {
    double poojaac = 2000;
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter how much amount u want to withdraw:");
	int a = sc.nextInt();
	
	int z = a%5;
	double x =poojaac-a;
	double y = x-0.50;
	poojaac = y;
	
	System.out.println(0<x ? ("Your account balance is:"+(y):( z)";
	
  }
}