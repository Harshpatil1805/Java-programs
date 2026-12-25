import java.util.*;
public class ass7
{
  public static void main(String []args)
  {
     Scanner sc = new Scanner (System.in);
	 System.out.println("Enter principal,rate and time:");
	 int p = sc.nextInt();
	 int t = sc.nextInt();
	 double r = sc.nextDouble();
	 
	 double simp = (p*r*t)/100;
	 
	 System.out.println(+simp);
  }
}