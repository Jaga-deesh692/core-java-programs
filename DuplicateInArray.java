package JavaInterview;

import java.util.HashSet;

public class DuplicateInArray {

	public static void main(String[] args) {
		
		//String s[]= {"Java","C","c++","Python","Java"};
		
//		boolean flag=false;
//		for(int i=0;i<s.length;i++)
//		{
//			for(int j=i+1;j<s.length;j++)
//			{
//				if(s[i]==s[j])
//				{
//					System.out.println("Find Duplicate Element :"+s[i]);
//					flag=true;
//				}
//			}
//		}
//		if(flag==false)
//		{
//			System.out.println("Duplicate element is Not Found");
//		}
		
		//Approach 2
		String s[]= {"Java","C","c++","Python","Java"};
		
		HashSet <String> langs=new HashSet();
		
//		langs.add("Java");
//		langs.add("Python");
//		langs.add("Java");
//		langs.add("C");
//		System.out.println(langs);
		
		for (String l : s) 
		{
			if(langs.add(l)==false)
			{
				System.out.println("found Duplicate Element"+l);
			}
		}
		
		
		
		
		
		
		
		
		
	}

}
