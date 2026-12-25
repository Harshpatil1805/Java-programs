import java.util.*;
public class ass2
{
   public static void main(String []args)
   {
     Scanner sc = new Scanner(System.in);
	 System.out.println("Enter 3 angel of Tringel:");
	 int tri1 = sc.nextInt();
	 int tri2 = sc.nextInt();
	 int tri3 = sc.nextInt();
	 
	 if(tri1+tri2+tri3==180)
	 {
	   System.out.println("It is a tringel");
	 }
	 else{
	   System.out.println("It is not a tringel");
	 }
   }
}