import java.util.*;
public class java
{
 public static void main(String[] args)
 {
   int a=50;
   
   Scanner sc = new Scanner(System.in);
   System.out.println("By default volume is:"+a);
   System.out.println("Enter What volume you want");
   int b = sc.nextInt();
   
  
   System.out.println(a>b ? "decrease volume by:"+(a-b):"increase volume by:"+(b-a));
 }
}