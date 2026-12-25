import java.util.*;
public class ass1
{
  public static void main(String []args)
  {
    Scanner sc=new  Scanner(System.in);
	System.out.println("Enter a veriable:");
	char ch=sc.next().charAt(0);
	
	if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
	  System.out.println("It's a vowale:"+ch);
	}
	else{
	  System.out.println("It is not a vowale:"+ch);
	}
  }
}