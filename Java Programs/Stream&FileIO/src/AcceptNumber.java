import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class AcceptNumber {

	public static void main(String[] args) {
         BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
         System.out.println("Enter the 'quit' to stop  " );
         String line;
         
         
         try {
			while(!((line=br.readLine()).equals("quit")))
			 {
				
				int num = Integer.parseInt(line);
						 
					          
					           
					        	   
					        	   for(int j=1;j<=num;j++)
					        	   {
					        		   if(num%j==0)
					        		   {
					        			   System.out.print(+j+",");
					        		   }
					        	
					        	   }
					        	  			        	   
					           }
					         
			 
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("Not a Number");
			e.printStackTrace();
			
		}
         finally
 		{
 			try {
 				br.close();
 			}catch(IOException e)
 			{
 				e.printStackTrace();
 				
 			}
	}

}
}
