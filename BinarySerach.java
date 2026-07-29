package Test;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySerach {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int []arr=new int[5];
		System.out.println("Enter 5 number :- ");
		
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		Arrays.sort(arr);
		System.out.println("Sorted Array :- "+Arrays.toString(arr));
		
		System.out.print("Enter search number :- ");
		
		int num=sc.nextInt();
		
		int left=0;
		int right=arr.length-1;
		boolean found=false;
		
		while(left<=right)
		{
			int mid=(right+left)/2;
			
			if(arr[mid]==num)
			{
				found=true;
				break;
			}
			else if(arr[mid]<num)
			{
				left=mid+1;
			}
			else
			{
				right=mid-1;
			}
		}
		if(found)
		{
			System.out.println(num+" is present");
		}
		else
			System.out.println(num+" is not present");
	}

}
