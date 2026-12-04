package main;

import java.util.*;


public class MyPriorityQueue {

	public static void main(String[] args) {

	Queue<String> q = new PriorityQueue<>();
	
	q.add("vedant");
	q.add("eeshan");
	q.add("kunal");
	q.add("yash");
	q.add("mayur");
	q.add("aashish");
	
	System.out.println("Header of Queue : "+q.peek());
	System.out.println("Elements removed from Priority queue : ");
	
	while(!q.isEmpty())
	{
		System.out.println(q.poll());
		System.out.println("Size :"+q.size());
		
	}
			 
		
		
		
		
		
		
		
	}

}
