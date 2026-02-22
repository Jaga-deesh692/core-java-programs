package JavaInterview;

import java.util.Scanner;

public class RevANumber {

	public static void main(String[] args) {
		
//		Scanner scan=new Scanner(System.in);
//		System.out.println("Enter a Number");
//		int num=scan.nextInt();
//		System.out.println(num);
//		int rev=0;
//		while(num!=0)
//		{
//			rev=rev*10 +num%10;
//			num=num/10;
//		}
//		System.out.println("The Reverse of The Given Number is"+rev);
	
		int num=12345;
		String reversed=new StringBuilder(String.valueOf(num)).reverse().toString();
		System.out.println("Reversed Number: "+reversed);
	
	
	
	
	
	}

}
