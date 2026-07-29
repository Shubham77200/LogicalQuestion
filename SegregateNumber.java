package Test;

public class SegregateNumber 
{
	public static void main(String[] args) 
	{
		int arr[]= {12,-7,5,-3,-1,9,-4};
		int [] seg=segregate(arr);
		
		for(int num : seg)
		{
			System.out.print(num+" ");
		}
	}

	public static int[] segregate(int[] arr) {
		int n=arr.length;
		int[] result =new int[n];
		int left=0;
		int right=n-1;
		
		for(int num : arr)
		{
			if(num<0)
			{
				result[left++]=num;
			}
			else
			{
				result[right--]=num;
			}
		}
		
		return result;
	}
}
