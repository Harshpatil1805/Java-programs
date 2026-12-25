import java.util.*;
public class pro7
{
  public static void main(String []args)
  {  int max=170;
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter your IQ:");
     int chef=sc.nextInt();
     chef +=7;
	 if(max>chef){
	  System.out.println("NO");
	 }
	 else{
	 System.out.println("YES");
	 }
     	 
  }
}