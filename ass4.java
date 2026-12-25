import java.util.*;
public class ass4
{
  public static void main(String []args)
  {
     Scanner sc = new Scanner(System.in);
	 System.out.println("Enter 2 angel of tringel:");
	 int ang1=sc.nextInt();
	 int ang2=sc.nextInt();
	 
	 int total=ang1+ang2;
	 int fine = 180-total;
	 System.out.println(+fine);
  }
}