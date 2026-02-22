package JavaInterview;

public class ReverseAString {

	public static void main(String[] args) {
		
//		String str="Jagadeesh";
//		String st=new StringBuilder(str).reverse().toString();
//		System.out.println(st);
		
		String str="Jagadeesh";
		String reversed="";
		
		for(int i=str.length()-1;i>=0;i--)
		{
			reversed=reversed+str.charAt(i);
		}
		System.out.println(reversed);
		
	}

}
