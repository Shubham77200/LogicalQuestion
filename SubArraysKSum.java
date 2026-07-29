package Test;

public class SubArraysKSum {

	public static void main(String[] args) 
	{
		int arr[]= {100,200,300,400};
		int k=2;
		System.out.println(kArraySum(arr,k));
	}

	private static int kArraySum(int[] arr,int k) 
	{
		int sum=0;
		if(k>=arr.length)
		{
			System.out.println("Invalid");
			return -1;
		}
		for(int i=-0;i<k;i++)
		{
			sum+=arr[i];
		}
		int max=sum;
		for(int i=k;i<arr.length;i++)
		{
			sum=sum-arr[i-k]+arr[i];
			if(sum>max)
				max=sum;
		}
		return max;
	}
}
