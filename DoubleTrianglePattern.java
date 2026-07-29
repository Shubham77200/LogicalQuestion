package Test;

public class DoubleTrianglePattern 
{
	public static void main(String[] args) 
	{
			for(int i=3;i>=1;i--)
			{
				for(int s=i;s>1;s--)
				{
					System.out.print(" ");
				}
				for(int j=3;j>=i;j--)
				{
					System.out.print(j);
				}
				for(int r=i+1;r<=3;r++)
				{
					System.out.print(r);
				}
				System.out.println();
			}
			for(int i=2;i<=3;i++)
			{
				for(int s=2;s<=i;s++)
				{
					System.out.print(" ");
				}
				
				for(int j=3;j>=i;j--)
				{
					System.out.print(j);
				}
				for(int r=i+1;r<=3;r++)
				{
					System.out.print(r);
				}
				System.out.println();
			}
	}
}
