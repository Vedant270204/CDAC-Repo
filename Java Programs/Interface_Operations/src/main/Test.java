package main;

import java.util.Scanner;

import interfacee.AdvIntOperations;
import interfacee.BasicIntOperations;
import sub.MyNymber;

public class Test {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n=sc.nextInt();
		
	
	             MyNymber n1=new MyNymber();
	             
               BasicIntOperations b=n1;
               AdvIntOperations a=n1;
               
               if(b.isOdd(n))
            	   System.out.println("Number is Odd");
               else
            	   System.out.println("Number is Even");
               
               
               if(a.isPrime(n))
            	   System.out.println("Number is Prime Number ");
               else
            	   System.out.println("Number is not Prime Number");
               
               
               System.out.println("Factorial : "+a.calFactorial(n));
	            
	            
		
		

	}

}
