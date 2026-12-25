import java.util.*;
public class pro3
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter how much amount you have in your account:");
    double acc=sc.nextInt();
	System.out.println("Enter how much amount you want to withdrawe:");
	double wed=sc.nextInt();
	 
	
	if(wed%5==0 && acc>=wed+0.50){
	acc=acc-wed-0.50;
	System.out.println(+acc);
	}
	else{
	System.out.println(+acc);
	}
  }
}