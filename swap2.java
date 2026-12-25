import java.util.*;
public class swap2
{
  public static void main(String x[])
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter A and B:");
	int A = sc.nextInt();
	int B = sc.nextInt();
	
	System.out.println("Before swap:"+A+" "+B);
	
	A = A^B;
	B = A^B;
	A = A^B;
	
	System.out.println("A:"+A+" "+"B:"+B);
	
  }
}