import java.util.*;
public class salary
{
  public static void main(String x[])
  {
	  Scanner scanner = new Scanner(System.in);
	  
	  int salary;
	  
	  System.out.println("Enter youtr salary: ");
	  salary = scanner.nextInt();
	  
	  int ba = salary*30/100;
	  int har = salary*30/100;
	  
	  int total = salary+ba+har;
	  
	  System.out.println("Your Total Salary: "+total);
  }
}