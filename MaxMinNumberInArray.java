package JavaInterview;

import java.util.Arrays;

public class MaxMinNumberInArray {

	public static void main(String[] args) {
		
		int a[]= {10,20,30,50,80,70};
//		
//		Arrays.sort(a);
//		int min=a[0];
//		int max=a[a.length-1];
//		
//		System.out.println("Minimum is:"+min);
//		System.out.println("Maximum is :"+max);
	
	int max=a[0];
	for(int i=1;i<a.length;i++)
	{
		if(a[i]>max)
		{
			max=a[i];
		}
	}
	System.out.println("Maximum is:"+max);
	
	int min=a[0];
	
	for(int i=1;i<a.length;i++)
	{
		if(a[i]<min)
		{
			min=a[i];
		}
	}
	
	System.out.println("Minimum is :"+min);
	
	
	
	
	
	
	
	
	
	}

}
