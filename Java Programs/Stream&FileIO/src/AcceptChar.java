
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class AcceptChar {

	public static void main(String[] args) {
		
		BufferedReader br=null;
		try {
			br= new BufferedReader(new InputStreamReader(System.in));
			System.out.println("Enter 'q' to exit");
			int  i=0;
			int aplhacount=0;
			int digitcount=0;
			while((i=br.read())!='q') {
				  char ch = (char) i;
				if((Character.isAlphabetic(i)))
						{
					        aplhacount++;
						}
				else if(Character.isDigit(i))
				{
					digitcount++;
				}
				System.out.println((char)ch);
				
			}
			System.out.println("Albhabet count is : "+aplhacount);
			System.out.println("Digit count is : "+digitcount);
		}catch(IOException e)
		{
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
