package demoo;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class MyClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
// accept string from user
		Set<Character> s= new HashSet<>();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String :  ");
		String str=sc.next();
		
		// show only unique character in string
		
		
		for(int i=0;i<str.length();i++)
		{
			char ch = str.charAt(i);
			
			if(s.contains(ch))
			{
				System.out.println(ch);
			}
			
			
	}
		
		sc.close();
		
	
	}

}
