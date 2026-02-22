package JavaInterview;

public class ReverseEachWordInAString {

	public static void main(String[] args) {
//		 Approach1
//		String str="WELCOME TO JAVA";
//		
//		String word[]=str.split(" ");
//		
//		String reverseString="";
//		
//		for (String W : word)
//		{
//			String reverseword="";
//			for(int i=W.length()-1;i>=0;i--)
//			{
//				reverseword=reverseword+W.charAt(i);
//			}
//			reverseString=reverseString+reverseword+" ";
//		}
//		System.out.println("The Rverse Word In The String is :"+reverseString);
		
		//Approach2
		
		String str="WELCOME TO JAVA";
		
		String[] words=str.split("\\s");
		
		String reverseword="";
		
		for (String w : words)
		{
			StringBuilder sb=new StringBuilder(w);
			sb.reverse();
			
			reverseword=reverseword+sb.toString()+" ";
		}
		
		System.out.println(reverseword);
		
		
		
		
		
		
		
		
		
	}

}
