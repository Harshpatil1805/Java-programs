import java.util.*;
public class pro28
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter you salary:");
	int salary=sc.nextInt();
	
	int hra=salary*10/100;
	int da=salary*5/100;
	
	int total=salary+hra+da;
	int nets=total*2/100;;
	int fine=total-nets;
	
	System.out.println("Total Salary:"+fine);
  }
}