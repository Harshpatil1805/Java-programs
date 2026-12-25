import java.util.*;
public class spy
{
  public static void main(String x[])
  {
    Scanner sc= new Scanner(System.in);
	System.out.println("Enter a 4 digit number:");
	int num=sc.nextInt();
	
	int num1=num/1000;
	int num2=(num/100)%10;
	int num3=(num/10)%10;
	int num4=num%10;
	
	int sum=num1+num2+num3+num4;
	int product=num1*num2*num3*num4;
	
	if(sum==product){
		System.out.println("It is a Spy number:"+num);
	}
	else{
		System.out.println("It is not a spy number:"+num);
	}
  }
}