import java.util.*;
public class cinterest
{
  public static void main(String x[])
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter Principal and Rate and Time:");
	int pr = sc.nextInt();
	int re = sc.nextInt();
	int ti = sc.nextInt();
	
	double ci = pr * Math.pow (1 + re/100.0, ti) - pr;
	
	System.out.printf("Compuond Interest: %.2f",ci);
  }
}