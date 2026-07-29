package Test;

public class ArrangeEvenOdd 
{
	public static void main(String[] args) 
	{
		int arr[]= {12,8,3,5,6,47};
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
			if(num%2==0)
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
