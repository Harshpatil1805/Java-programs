import java.util.*;
public class palindrome
{
  public static void main(String x[])
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter a 3 digit number to check its palindrome or not:");
	int num=sc.nextInt();
	
	String revars = new StringBuilder(String.valueOf(num)).reverse().toString();
	
	if (String.valueOf(num).equals(revars)){
		System.out.println("Number is Palimdrome:"+num);
	}
	else{
		System.out.println("Number is not a palindrome:"+revars);
	}

  }
}