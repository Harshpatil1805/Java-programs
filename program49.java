import java.util.*;
public class program49
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your marks");
	int marks=sc.nextInt();
	
	System.out.println(marks>=75 ? (marks>=90 ? "Excellent" : "Good") : (marks>=50 ? "Average" : "Poor"));
  }
}