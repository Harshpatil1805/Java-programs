import java.util.*;
public class pro5
{
 public static void main(String []args)
 {
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter your credit score:");
   int cre=sc.nextInt();
   
   if(cre>750){
    System.out.println("YES");
   }
   else{
    System.out.println("NO");
   }
 }
}