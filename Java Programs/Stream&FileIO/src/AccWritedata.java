import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class AccWritedata {

	public static void main(String[] args) throws IOException {
		BufferedReader br=null;
		FileWriter fw=null;
		
		br=new BufferedReader(new InputStreamReader(System.in));
		fw=new FileWriter("D:\\Know-it\\JAVA\\mydata.txt");
		
         System.out.println("Enter the Data,Use quit to stop");
         String line;
         while(!((line=br.readLine()).equals("quit")))
         {
        	 fw.write(line+"\n");
         }
         
         br.close();
         fw.close();
	}
	

}
