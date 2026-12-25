import java.util.*;
public class pro4
{
 public static void main(String []args)
 {
   Scanner sc=new Scanner(System.in);
   System.out.println("Enter how many guards is there:");
   int guard=sc.nextInt();
   System.out.println("Enter how many apply you have:");
   int app=sc.nextInt();
   
   if(guard<=app){
   System.out.println("YES");
   }
   else{
   System.out.println("NO");
   }
 }
}