package JavaInterview;

public class Swapping {

	public static void main(String[] args) {
		
//		int a=10;
//		int b=20;
//		int temp;
//		 System.out.println("Befor Swappping of a="+a+" "+"b="+b+"");
//	
//		 temp=b;
//		 b=a;
//		 a=temp;
//		 
//		 System.out.println("After Swapping of a="+ a+" "+"b="+b+"" );

		//With out using Third Variable
	
//		int a=10;
//		int b=20;
//		 System.out.println("Befor Swappping of a="+a+" "+"b="+b+"");
//		 a=a+b;
//		 b=a-b;
//		 a=a-b;
//		 System.out.println("After Swappping of a="+a+" "+"b="+b+"");
		
	//By using xor^ Operator
		int a=10;
		int b=20;
		 System.out.println("Befor Swappping of a="+a+" "+"b="+b+"");
		 a=a^b;
		 b=a^b;
		 a=a^b;
		 System.out.println("After Swappping of a="+a+" "+"b="+b+"");
		
	}

}
