package demo;

public class Arithmatic {
	
	public static void main(String[] args) {
		  int num1=Integer.parseInt(args[0]);
		  int num2  =Integer.parseInt(args[1]);
		  String Sign=args[2];
		 try { 
		  switch (Sign) {
		case "+": {
			
			System.out.println("Addition : "+(num1+num2));
			break;
		}
		case "-":{
			System.out.println("Substraction : "+(num1-num2));
			break;
		}
		case "x":{
			System.out.println("Multiplication : "+(num1*num2));
			break;
		}
		case"/":{
			System.out.println("Division : "+(num1/num2));
			break;
		}
			
		default:{
			System.out.println("Enter valid sign ");
		}
		  
		  }
		
	}catch (Exception e) {
		e.printStackTrace();
	}
	}

}

