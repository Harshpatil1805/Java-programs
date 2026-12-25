import java.util.*;
public class ass6
{
  public static void main(String []args)
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter units:");
	int unit=sc.nextInt();
	
	if(unit<=50)
	{
	   double bill=unit/0.50;
	  System.out.println("RS:"+bill);
	}
	else if(unit<=100)
	{
	   double bill=unit/0.75;
	   System.out.println("RS:"+bill);
	}
	else if(unit<=150)
	{
	   double bill = unit/1.20;
	   System.out.println("RS:"+bill);
	}
	else if (unit<=250)
	{
	   double bill = unit/1.50;
	   System.out.println("RS:"+bill);
	}
	else{
		 double bill = unit/1.50;
		 double fine = bill+(bill*20)/100;
		 System.out.println("RS:"+fine);
		 
	}
  }
}