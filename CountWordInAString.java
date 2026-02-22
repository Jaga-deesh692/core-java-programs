package JavaInterview;

import java.util.Scanner;

public class CountWordInAString {

	public static void main(String[] args) {

		Scanner scan=new Scanner(System.in);
		System.out.println("Enter A String");
		
		String s=scan.nextLine();
//		s.length();
//		int count=1;
//		for(int i=0;i<s.length()-1;i++)
//		{
//			if((s.charAt(i)==' ')&&(s.charAt(i+1)!=' '))
//			{
//				count++;
//			}
//		}
//		System.out.println("Number of words in a String:"+count);
		
		
		String[] words=s.trim().split("\\s");
		
		System.out.println("The words in aString is:"+words.length);
		
		
		
		
		
		
	}

}
