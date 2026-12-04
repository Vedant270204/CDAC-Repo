package main;

import java.util.Set;
import java.util.TreeSet;

public class IntegerTreeSet {

	public static void main(String[] args) {

		Set<Integer> set = new TreeSet<>((a,b)->Integer.compare(b, a));
		
		set.add(50);
		set.add(10);
		set.add(60);
		set.add(70);
		set.add(10);
		set.add(90);
		set.add(30);
		
		System.out.println("Elements in decending order : ");
		
		for(Integer i : set)
		{
			System.out.println(i);
		}
	}

}
