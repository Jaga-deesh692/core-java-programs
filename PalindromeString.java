package JavaInterview;

public class PalindromeString {

	public static void main(String[] args) {

		String s="JaaJ";
		String st=s;
		String rev="";
		for(int i=s.length()-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
		}
		System.out.println("The Reversed String="+rev);
		
		if(st.equals(rev))
		{
			System.out.println("The given String is Palindrome");
		}
		else
		{
			System.out.println("The Given String is not a Palindrome");
		}
	
	
	
	}

}
