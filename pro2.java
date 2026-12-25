import java.util.*;
public class pro2
{
 public static void main(String []args)
 {
   Scanner sc =new Scanner(System.in);
   System.out.println("How much voluem your tv has right now:");
   int tv=sc.nextInt();
   System.out.println("what volume you want in your tv:");
   int vol=sc.nextInt();
   
   if(tv>vol){
    int x=tv-vol;
	System.out.println("You need to press volume- button:"+x+" times");
   }
   else{
     int y=vol-tv;
	 System.out.println("You need to press volume+ button:"+y+" times");
   }
 }
}