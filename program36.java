import java.util.*;
public class program36
{
  public static void main(String []argss)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter cost price:");
	int cost=sc.nextInt();
	System.out.println("Enter selling price:");
	int sell=sc.nextInt();
	
	if(sell>cost)
	{ 
      int profit=sell-cost;
	  System.out.println("Profit:"+profit);
	}
	else if(cost>sell)
	{
		int loss=cost-sell;
	  System.out.println("Loss:"+loss);
	}
	else 
	{
	  System.out.println("No profit no loss");
	}
  }
}