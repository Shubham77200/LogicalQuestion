package Test;

import java.util.Scanner;

public class Factorial 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number :- ");
		int no=sc.nextInt();
		 System.out.println("The Factorial Of Number is "+fact(no));
	}
	public static int fact(int num)
	{
		int fact=1;
		if(num==0 || num==1)
			return 1;
		else
		fact=num*fact(num-1);
		
		return fact;
		
	}
}
