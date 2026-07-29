package Test;

public class MaxMinFromArray 
{
	public static void main(String[] args) 
	{
		int arr[]= {1,2,3,4,5,6,7};
		int n =arr.length;
		System.out.print("Original Array :-  ");
		
		for(int i=0;i<n;i++) 
			{
				System.out.print(arr[i]+" ");
			}
			reArrange(arr, n);
			System.out.println();
			System.out.print("Modified Array :- ");
			for(int i=0;i<n;i++) 
			{
				System.out.print(arr[i]+" ");
			}
		}
		public static void reArrange(int[] arr,int n)
		{
			int[] temp=new int[n];	
			int small=0;
			int large=n-1;
			boolean flag=true;
			
			for(int i=0;i<n;i++)
			{
				if(flag)
				{
					temp[i]=arr[large--];
				}
				else
				{
					temp[i]=arr[small++];
				}
				flag= !flag;
			}
			
			for(int i=0;i<n;i++)
			{
				arr[i]=temp[i];
			}
		}

	

}
