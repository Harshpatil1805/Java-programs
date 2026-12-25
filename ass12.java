import java.util.*;
public class ass12
{
  public static void main(String []args)
  {
    Scanner sc =new Scanner(System.in);
	System.out.println("Enter How many candy you want:");
	int m=sc.nextInt();
	int n=10;
	int k=5;
	
	if(m<=5 && m>0){
	  System.out.println("Candy sold:"+m);
	  System.out.println("Candy remaning:"+(n-m));
	}
	else{
	  System.out.println("Can't sell that many candy");
	}
	
  }
}