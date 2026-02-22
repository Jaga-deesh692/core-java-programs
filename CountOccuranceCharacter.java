package JavaInterview;

public class CountOccuranceCharacter {

	public static void main(String[] args) {

		String s="Java Programming Java  oops";
		
		int total=s.length();
		
		int total_afterremove=s.replace("J","").length();
		
		int count=total-total_afterremove;
		
		System.out.println(count);
		
		
		
		
		
		
		
		
		
		
	}

}
