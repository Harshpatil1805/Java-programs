import java.util.*;
public class program44
{
  public static void main(String []args)
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter your basic salary:");
	int salary=sc.nextInt();
	
	int hra=salary*50/100;
	int da=salary*25/100;
	int total=salary+hra+da;
	
	System.out.println("Gross salary"+total);
	
  }
}