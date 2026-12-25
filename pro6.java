import java.util.*;
public class pro6
{
  public static void main(String []args)
  {
    int clas=120;
	int add=55;
    Scanner sc=new Scanner(System.in);
	System.out.println("How many people wants to join class:");
	int join= sc.nextInt();
	int total=clas-add;
	clas=total;
	if(join<=clas){
	System.out.println("YES");
	}
	else{
	System.out.println("NO");
	}
  }
}