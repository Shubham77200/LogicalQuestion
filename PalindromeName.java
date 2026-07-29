package Test;

import java.util.Scanner;

public class PalindromeName 
{
	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter Word :- ");
		String str1=sc.next();
		
		 char [] ch1=str1.toCharArray();
		 
		 boolean flag= false;
		 int len=ch1.length-1;
		 int h=len/2;
		 
		 for(int i=0;i<h;i++)
		 {
			 if( ch1[i] != ch1[len-i] )
			 {
				 flag=true;
				 break;
			 }
		 }
		 if(flag)
		 {
			 System.out.println("Not Palindrome");
		 }
		 else
		 {
			 System.out.println(" Palindrome");
		 }
		 sc.close();
	}

}
