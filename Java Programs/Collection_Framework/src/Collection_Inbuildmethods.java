import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;
import java.util.function.Consumer;

public class Collection_Inbuildmethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a List Size : ");
		int size=sc.nextInt();
		
		
		
		List<String> list = new ArrayList<>(size);
		System.out.println("Enter a elements in list  : ");
		for(int i=0;i<size;i++)
		{
			list.add(sc.next());
		}
		
		System.out.println("Elements are  : "+list);
 	   System.out.println("*****************************************");

			
		
		//Display numbers of elements in collection
 	  System.out.println("****************Size Of Coolection*************************");
	       System.out.println("Size of Collection : "+list.size());
    	  

	       
	       //Display all the string from collection using advance for loop
	       System.out.println("******************Advance For loop***********************");
	       for(String s:list)
	    	   
	       {
	    	   
	    	   System.out.println(s);
	    	  
	       }
	       
	       //
	       //Display all the string from collection using iterator
	       
	       Iterator<String> it = list.iterator();
	       System.out.println("*******************Iterator**********************");
	       while(it.hasNext())
	       {
	    	
	    	  System.out.println(it.next());
	    	  

	       }
	       
	     //  Display all the string from collection to last element to frist element
	       System.out.println("*******************List Iterator**********************");
	       ListIterator<String> lit=list.listIterator();
	    	   while(lit.hasNext()) 
	    		   lit.next();
	    	    
	    	   while(lit.hasPrevious())
	    	   
	    		   System.out.println(lit.previous());
	    	   
	    	   
	    	   //Display all the string from collection using forEach Method
	    	   System.out.println("*******************Using ForEach Operator**********************");
//	    	   list.forEach(new Consumer<String>() {
//	    		   public void accept(String s) {
//					System.out.println(s);
//				}
//			});
	    	   
	    	   list.forEach(t->System.out.println(t));
	    	   
	    	   
	    	   System.out.println("*****************Sorted List*****************");
	    	   Collections.sort(list);
	    	   
	    	   System.out.println("*****************Reveresd Oreder*****************");
	    	   Collections.reverse(list);
	    	   System.out.println(list);
	    	   System.out.println("***************");
	    	   Collections.reverseOrder();
	    	   System.out.println(list);
	    	   
	    	   
	    	   System.out.println("***********************************************");
	    	   
	    	   System.out.println("Enter a string to search is present or not :");
	    	   String str=sc.next();
	    	   Collections.sort(list);
	    	   System.out.println(list);
	    	   int index = Collections.binarySearch(list, str);
	    	   System.out.println("index :"+index);
	    	   
	    	   

	}



	

}
