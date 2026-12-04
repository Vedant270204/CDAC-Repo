package main;

import java.util.Set;
import java.util.TreeSet;

public class VowelTreeSet {

	
	public static int countVowels(String str)
	{
		int count=0;
		
		for(int i=0;i<str.length();i++)
		{
			char ch=Character.toLowerCase(str.charAt(i));
			
			if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u')
			{
				count++;
			}
		}
		
		return count;
	}
	

	public static void main(String[] args) {
		Set<String> set=new TreeSet<>((s1,s2)->{
		
		int v1=countVowels(s1);
		int v2=countVowels(s2);
		
		if(v1 != v2) {
			return Integer.compare(v2, v1);
		}
			return s1.compareTo(s2);
		});

		
		 set.add("Vedant");
		 set.add("Rohit");
		 set.add("Virat");
		 set.add("Yash");
		 set.add("Eeshan");
		 set.add("Kunal");
		 set.add("Anuj");
		 set.add("Tushar");
		 
		 System.out.println(set);
	}

}
