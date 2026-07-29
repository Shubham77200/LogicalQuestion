package Test;

import java.util.Scanner;

public class CountWordInArray
{
	public static void main(String[] args) 
	{
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter a paragraph :- ");
		String paragraph=sc.nextLine().toLowerCase();
		
		String [] words= {"Car","Truck"};
				
		for(String word : words)
		{
			String lowerWord=word.toLowerCase();
			int count=0;
			int index=0;
			
			while((index=paragraph.indexOf(lowerWord,index))!=-1)
			{
				count++;
				index += lowerWord.length();
			}
			System.out.println(word+" occured "+count);
		}
		sc.close();
	}

}

