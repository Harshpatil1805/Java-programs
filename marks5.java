import java.util.*;
public class marks5
{
   public static void main(String x[])
   {
     Scanner scanner = new Scanner(System.in);
	 System.out.println("Enter Your any 5 Subject Marks:");
	 int sub1=scanner.nextInt();
	 int sub2=scanner.nextInt();
	 int sub3=scanner.nextInt();
	 int sub4=scanner.nextInt();
	 int sub5=scanner.nextInt();
	
	 int total=sub1+sub2+sub3+sub4+sub5;
	 
	 double perc=total/5;
	 System.out.println("Total Marks:"+total);
	 System.out.println("Percentge: "+perc);
   }
}