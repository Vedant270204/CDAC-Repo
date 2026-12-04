package mainn;

import java.util.Arrays;

import demoo.MyClass;

public class ArrayOpertaions {

	public static void main(String[] args) {
		Integer arr[]= {10,90,60,20,50};
		MyClass.printArray(arr);
		MyClass.searchArray(arr, 10);
		MyClass.sort(arr);
		MyClass.printArray(arr);
		
		System.out.println("***************************************");
		
		String s[]= {"Vedant","Mayur","Shahu","Yash"};
		MyClass.printArray(s);
		MyClass.searchArray(s, "Shahu");
		MyClass.sort(s);
		MyClass.printArray(s);
		
		System.out.println("***************************************");
		
		Double d[]= {5.1,5.1,7.8,9.6,8.5};
		MyClass.printArray(d);
		MyClass.searchArray(d, 5.8);
		
		System.out.println("***************************************");
		
		Float f[]={1.1f,5.6f,7.8f,6.6f,4.5f};
		MyClass.printArray(f);
		
		System.out.println("***************************************");
		
		Character ch[]= {'A','P','P','L','E'};
		MyClass.printArray(ch);
		
		
		

	}

}
