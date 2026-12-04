import java.io.BufferedReader;
import java.io.InputStreamReader;

public class AcceptString {

	public static void main(String[] args) throws Exception{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter the 'quit' to stop  " );
	    String line;
	    String maxline="";
	    int max = 0;
	    
	    while(!((line=br.readLine()).equals("quit")))
	    {
	    	if(max < line.length())
	    	{
	    		max=line.length();
	    		maxline=line;
	    		
	    	}
	    }
	    System.out.println(maxline);
	    System.out.println("Length of charcters of maximum line : "+max);
	    br.close();
	    
	
		
	}

}
