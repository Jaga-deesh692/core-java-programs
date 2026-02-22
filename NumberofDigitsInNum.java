package JavaInterview;

public class NumberofDigitsInNum {

	public static void main(String[] args) {
		
		int num=123456;
		int count=0;
		
		int n=num;
		
		while(n!=0)
		{
			n=n/10;
			count++;
		}
		System.out.println("Number of digits in"+num+"="+count);
	}

}
