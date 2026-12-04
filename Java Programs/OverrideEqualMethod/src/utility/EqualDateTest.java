package utility;

public class EqualDateTest {

	public static void main(String[] args) {
		
			//reference equality
			//equals method from class Object
			/*Date d1 = new Date(1,1,1999);
			Date d2 = new Date(12,1,1998);
			System.out.println(d1 == d2);    //false*/
			
			/*Date d1 = new Date(1,1,1999);
			Date d2 = new Date(1,1,1999);
			System.out.println(d1 == d2);     //false*/
			
			/*Date d1 = new Date(1,1,1999);
			Date d2 = d1;
			System.out.println(d1 == d2);*/    //true	
			
			/*Date d1 = new Date(1,1,1999);
			Date d2 = new Date(12,1,1998);
			System.out.println(d1.equals(d2)); */     //false
			
			Date d1 = new Date(1,1,1999);
			Date d2 = d1;
			System.out.println(d1.equals(d2));      //true
			
			/*Date d1 = new Date(1,1,1999);
			Date d2 = new Date(1,1,1999);
			System.out.println(d1.equals(d2)); */    //false
			
			//equals method overrding in Date class
//			Date d1 = new Date(1,1,1999);
//			Date d2 = new Date(1,1,1998);
//			System.out.println(d1.equals(d2));   
//			


	}

}
