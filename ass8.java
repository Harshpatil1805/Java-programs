import java.util.*;
public class ass8
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter Principal,Time,Rate:");
	int p=sc.nextInt();
	int t=sc.nextInt();
	double r=sc.nextDouble
	();
	
	double ci= p * Math.pow(1+r/100,t);
	
	System.out.println("commpound interest:"+ci);
  }
}