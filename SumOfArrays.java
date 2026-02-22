package JavaInterview;

public class SumOfArrays {

	public static void main(String[] args) {
		
		int arr[]= {10,20,30,40,50};
		int sum=0;
		
		for(int i=0;i<=arr.length-1;i++)
		{
			sum=sum+arr[i];
		}
		System.out.println("The sum of Given Array is"+sum);
		
	}

}
