package JavaInterview;

import java.util.Arrays;

public class TwoArraysAreEqualOrNot {

	public static void main(String[] args) {
		
		int a[]= {1,2,3,4,5,6};
		int b[]= {1,2,3,4,5,6};
		
		//System.out.println(Arrays.equals(a, b));
		
		if(a.length !=b.length)
		{
			System.out.println("The two arrays are not equal");
		}
		else
		{
			boolean equal=true;
			System.out.println(equal);
			for(int i=0;i<a.length;i++)
			{
				if(a[i] !=b[i])
				{
					equal=false;
					break;
				}
			}
			if(equal) {
				System.out.println("The arrays are Equal");
			}
			else
			{
				System.out.println("The arrays are not equal");
			}
		}
	}

}
