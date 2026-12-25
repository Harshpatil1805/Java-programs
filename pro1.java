import java.util.*;
public class pro1
{
  public static void main(String [] args)
  {
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter taxi1 rate and taxi2 rate");
	int taxi1=sc.nextInt();
	int taxi2=sc.nextInt();
	
	if(taxi1<taxi2){
	System.out.println("First");
	}
	else if (taxi1==taxi2){
	System.out.println( "Any");
	}
	else{
	System.out.println("Second");
	}
  }
}