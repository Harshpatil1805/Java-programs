import java.util.*;
public class program31
{
   public static void main(String []args)
   {
     Scanner sc=new Scanner(System.in);
	 System.out.println("Enter a number to find out even or odd:");
	 int num=sc.nextInt();
	 
	 if(num%2==0)
	 {
	   System.out.println("Even");
	 }
	 else
	 {
	   System.out.println("Odd");
	 }
   }
}