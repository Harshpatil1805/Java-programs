import java.util.*;
public class program39
{
  public static void main(String []args)
  {
     Scanner sc=new Scanner(System.in);
	 System.out.println("Enter a cherecter to check whither it is a vowel:");
	 char ch=sc.next().charAt(0);
	 
	 ch=Character.toLowerCase(ch);
	 switch(ch)
	 {
	   case 'a','e','i','o','u':   
          System.out.println("Vowel");	      
	   break;
	   default:
	    System.out.println("Cansonent");

	 }
  }
}