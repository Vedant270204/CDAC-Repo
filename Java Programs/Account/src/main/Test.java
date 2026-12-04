package main;


import java.util.Scanner;

import subb.RecurrentAcc;
import subb.SavingAcc;
import superr.Account;

public class Test {

	public static void main(String[] args) {

         Scanner sc=new Scanner(System.in);
         Account a[]=new Account[5];
         
         for(int i=0;i<a.length;i++)
         {
        	 System.out.println("\nEnter a account : "+(i+1));
        	 System.out.println("Enter account type [1.Saving Acc,2.Recurrent Acc]");
        	 
        	 int type=sc.nextInt();
        	 System.out.println("Enter account number: ");
        	 int accno=sc.nextInt();
        	 
        	 System.out.println("Enter a name :");
        	 String name=sc.next();
        	 
        	 System.out.println("Enter a balance: ");
        	 double balance=sc.nextDouble();
        	 
        	  if(type==1)
        	  {
        		  a[i]=new SavingAcc(accno, name, balance);
        	  }
        	  else
        	  {
        		  System.out.println("Enter installment amount : ");
        		  double installment=sc.nextDouble();
        	  }
        	  
        	  System.out.println("Enter the number of intsallment : ");
        	  int no=sc.nextInt();
        	  
        	  a[i]=new RecurrentAcc(accno, name, balance, i, no);
        	  
        	  System.out.println("Enter amount to withdraw : ");
              double amount=sc.nextDouble();
              a[i].withdraw(amount);
         }
         System.out.println("------------------------------------------------------");
         for(int i=0;i<a.length;i++)
         {
        	 System.out.println("\n Account :"+(i+1));
        	 a[i].display();
        	 
        	 System.out.println("Calculated balance : "+a[i].calBalance());
         }

        
	}

}
