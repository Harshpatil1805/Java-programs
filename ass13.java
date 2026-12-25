import java.util.*;
public class ass13
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter how many g weight cloths have:");
	int w=sc.nextInt();
	
	if (w>0 && w<=2000){
	 System.out.println("25 min");
	}
	else if (w>2000 && w<=4000){
	 System.out.println("35 min");
	}
	else if (w>4000 && w<=7000){
	  System.out.println("45 min");
	}
	else if (w==0){
	  System.out.println("0 min");
	}
	else if (w<0){
	  System.out.println("invilide Input");
	}
	else{
	  System.out.println("Overloded");
	}
  } 
}