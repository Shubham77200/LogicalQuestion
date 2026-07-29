package Test;

import java.util.Scanner;

public class WordOccurrence {

	public static void main(String[] args) 
	{
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter a sentence :- ");
		String str=sc.nextLine();
		
		System.out.print("Enter a word to search :- ");
		String word=sc.nextLine();
		
		str=str.toLowerCase();
		
		word=word.toLowerCase();
		
		int count=0;
		int index=0;
		
		while((index=str.indexOf(word,index))!=-1)
		{
			count++;
			index=index+word.length();
		}
		System.out.println(word+" occurred => "+count);
		sc.close();
	}
}

