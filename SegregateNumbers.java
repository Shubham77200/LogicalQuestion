package Test;

import java.util.Arrays;

public class SegregateNumbers 
{
	public static void main(String[] args) 
	{
		int arr[]= {19,-13,15,-12,-18,-16,1,3};
		
		int left =0;
		int right=arr.length-1;
		
		while(left<right)
		{
			if(arr[left]<0)
			{
				left++;
			}
			else if(arr[right]>0)
			{
				right--;
			}
			else
			{
				int temp=arr[left];
				arr[left]=arr[right];
				arr[right]=temp;
				left++;
				right--;
			}
		}
		System.out.println("Segragated Array :- "+Arrays.toString(arr));
		
		int []cpyarr=Arrays.copyOf(arr, arr.length);
		
		Arrays.sort(cpyarr);
		
		System.out.println("Sorted Array :- "+Arrays.toString(cpyarr));
	
	}

}
