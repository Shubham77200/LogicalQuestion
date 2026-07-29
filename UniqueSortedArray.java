package Test;

import java.util.Arrays;

public class UniqueSortedArray 
{
	
	public static void main(String[] args) 
	{
		int arr[]= {1,1,2,2,2,5};
		printUniqueArray(arr);
	}

	private static void printUniqueArray(int[] arr) 
	{
		Arrays.sort(arr);
		int count=0;
		int previous=Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]!=previous)
			{
				System.out.print(arr[i]+" ");
			}
			previous=arr[i];
		}
		
	}
}
