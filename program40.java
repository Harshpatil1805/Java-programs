import java.util.*;
public class program40
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter a character:");
	char ch =sc.next().charAt(0);
	
	if (Character.isLetter(ch))
	{
	   System.out.println("It is a character");
	}
	else if (Character.isDigit(ch))
	{
	  System.out.println("It is a digit");
	}
	else
	{
	  System.out.println("It is a special character");
	}
  }
}