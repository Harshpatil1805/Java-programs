import java.util.*;
public class neon
{
  public static void main(String x[])
  {
    Scanner sc= new Scanner(System.in);
	System.out.println("Enter a number to see its neon or not:");
	int num= sc.nextInt();
	
	int squr=num*num;
	
	int squr1=num/10;
	int squr2=num%10;
	
	int total=squr1+squr2;
	
	if (num==total){
	   System.out.println("It is a Neon Number");
	   }
	else {
	   System.out.println("It is not a Neon Number");
	   }
	
	
  }
}