package main;


import java.time.LocalDateTime;
import java.util.Set;
import java.util.TreeSet;

import demo.Mail;

public class main_Mail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Set<Mail> m=new TreeSet<>();
        LocalDateTime ld1  =LocalDateTime.of(2000, 12, 3, 3, 22, 56); 
       m.add(new Mail(1001, "abc@12", "Congrats", "You got selected", ld1));
       
       LocalDateTime ld2  =LocalDateTime.of(2000, 1, 27, 4, 12, 16); 
       m.add(new Mail(1002, "pqr@12", "hello", "You got selected", ld2));
       
       LocalDateTime ld3  =LocalDateTime.of(2001, 8, 4, 9, 22, 16); 
       m.add(new Mail(1003, "xyz@12", "see you", "You got selected", ld3));
       
       LocalDateTime ld4  =LocalDateTime.of(2002, 9, 15, 6, 17, 36); 
       m.add(new Mail(1004, "abc@12", "Congrats", "You got selected", ld4));
       
       
       for(Mail mm:m)
       {
    	   System.out.println(mm);
       }
        
	}

}
