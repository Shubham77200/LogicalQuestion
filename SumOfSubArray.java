
package Test;

import java.util.Scanner;

public class SumOfSubArray 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Base Size :- ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		
		for(int i=0;i<arr.length;i++)
		{
			System.out.print("Enter the "+i+" index value :- ");
			arr[i]=sc.nextInt();
		}
		System.out.print("Enter The Target Value :- ");
		int target=sc.nextInt();
		
		int sum=0;
		int start=0;
		
		for(int i=0;i<arr.length;i++)
		{
			sum=sum+arr[i];
			if(sum>target)
			{
				sum=sum-arr[start];
				start++;
			}
			if(sum==target)
			{
				System.out.print("["+(start+1));
				System.out.print(","+(i+1)+"]");
				return;
			}
		}
		System.out.println("-1");
	}

}
