package Test;

import java.util.Scanner;

public class FibonacciPattern {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number :- ");
		int num=sc.nextInt();
		int num1=0;
		int num2=1;
		int num3;
		
		for(int i=1;i<=num;i++)
		{
			for(int j=1;j<=i;j++)
			{
				num3=num1+num2;
				System.out.print(" "+num3);
				num1=num2;
				num2=num3;
			}
			System.out.println();
		}

	}

}



