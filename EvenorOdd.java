package JavaInterview;

public class EvenorOdd {

	public static void main(String[] args) {
		
		int n=123456789;
		int evencount=0;
		int oddcount=0;
		
		while(n!=0)
		{
			int digit=n%10; //extract last digit
			if(digit%2==0)
			{
				System.out.println("The  Number is even");
				evencount++;
			}
			else
			{
				System.out.println("The number is odd");
				oddcount++;
			}
			n=n/10;//Remove last Digit
			
		}
		
		System.out.println("the even count is="+evencount);
		System.out.println("the odd count is="+oddcount);
		
		
		
		
		
		
	}

}
