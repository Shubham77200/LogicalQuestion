package Test;

import java.util.Scanner;

public class ReverseBinary 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number :- ");
		int num=sc.nextInt();
		
		while(num!=0)
		{
			int rev=num%2;
			System.out.print(rev);
			num/=2;
		}
	}

}
