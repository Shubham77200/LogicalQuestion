package Test;

import java.util.Scanner;

public class CountNumberOfWords 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Sentence :- ");
		String str=sc.nextLine();
		
		str=str.trim();
		
		char ch[]=str.toCharArray();
		int count =0;
		for(int i =0;i<str.length();i++)
		{
            if (ch[i] != ' ' && (i == 0 || ch[i - 1] == ' ')) 
            {
                count++;
            }
				
		}
		System.out.println(count);
	}

}
