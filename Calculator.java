public class Calculator
{
         private int no1;
         private int no2;

       
        Calculator(int no1,int no2)
			{
                              this.no1=no1;
				this.no2=no2;			

			}
           public void addition()
				{
					System.out.println("Addition : " + no1+no2);
					
				}
	  public void substaction()
				{
					System.out.println("Substraction : " + (no1-no2));
					
				}
           public void multiplication()
				{
                                        System.out.println("Multiplication : " + no1*no2);					
				}

            public void  division()
				{
                                        
                                        if(no2!=0){
                                        System.out.println("Divison : " + no1/no2);
                                       } else{
                                           System.out.println("Denominator can't be zero " );     
					}
                                        
				}

         
 

}













					
