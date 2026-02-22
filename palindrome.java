package JavaInterview;

public class palindrome {

	public static void main(String[] args) {
		
		int num=1221;
		int org_num=num;
		int rev=0;
		
		while(num!=0)
		{
			rev=rev*10 +num%10;
			num=num/10;
		}
		System.out.println("The rev of a number is="+rev);
	
	if(org_num==rev)
	{
		System.out.println("The given Number is Palindrome");
	}
	else
	{
		System.out.println("The given Number is not a Plaindrome");
	}
	

}
}

