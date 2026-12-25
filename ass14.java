import java.util.*;
public class ass14
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter Total monkeys:");
	int m=sc.nextInt();
	System.out.println("Enter Banana per monkeys:");
	int b=sc.nextInt();
	System.out.println("Enter peanuts per monkeys:");
	int p=sc.nextInt();
	System.out.println("Enter Total Banana:");
	int tb=sc.nextInt();
	System.out.println("Entee Total peanuts:");
	int tp=sc.nextInt();
	
	int tm=(tb/b)+(tp/p);
	int fm=(tb%b)+(tp%p);
	
	int t=m-(tm+fm);
	
	System.out.println(+t);
  }
}