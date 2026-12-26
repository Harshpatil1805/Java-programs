import java.util.*;
public class program32
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter 3 angels of trangel:");
	int ang1=sc.nextInt();
	int ang2=sc.nextInt();
	int ang3=sc.nextInt();
	
	if(ang1+ang2+ang3==180)
	{
	  System.out.println("Valid trangel");
	}
	else{
	  System.out.println("Not a valid trangel");
	}
  }

}