import java.util.*;
public class swap
{
  public static void main(String x[])
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter A and B:");
    int A = sc.nextInt();
	int B = sc.nextInt();
	int C = A;
	
	 A = B;
	 B = C;
	
	System.out.println("A:" +A+" "+"B:"+B); 
	
	
  }
}