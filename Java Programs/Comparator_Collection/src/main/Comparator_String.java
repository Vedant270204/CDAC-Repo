package main;

import java.util.Comparator;

import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Comparator_String  {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a 5 strings : ");
		 Set<String> set= new TreeSet<String>();
		for(int i=0;i<5;i++) {
		     set.add(sc.next());
		}
		
		System.out.println(set);
		
		
		Comparator<String> comp=(s1,s2)->
		{
			if(s1.length()!=s2.length()) {
				
				return Integer.compare(s1.length(), s2.length());
			}
				return s1.compareTo(s2);
		};
			
			
	
		
		System.out.println("Strings in sorted order : ");
		
		for(String s:set)
		{
			System.out.println(s);
		}
			
	
	

		
	

	}

}
