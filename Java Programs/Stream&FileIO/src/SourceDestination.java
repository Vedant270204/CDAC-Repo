
import java.io.*;

public class SourceDestination {

	public static void main(String[] args) {
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		try
		{
			System.out.println("Enter the source file name : ");
			String sourcePath= br.readLine();
			
			System.out.println("Enter the destination file name : ");
			String DestinationPath=br.readLine().trim();
			
			copyFile(sourcePath,DestinationPath);
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}

	}

	private static void copyFile(String sourcePath, String destinationPath) throws FileNotFoundException, IOException {
		  File soureFile = new File(sourcePath);
		  
		  if(!soureFile.exists())
		  {
			  System.out.println("Error the sourse file not exits");
		  }
		try(FileInputStream in=new FileInputStream(sourcePath);
				FileOutputStream out=new FileOutputStream(destinationPath))
						{
					byte[] buffer = new byte[100];
					int bytesRead;
					
					while((bytesRead=in.read(buffer))!=-1)
					{
						out.write(buffer,0,bytesRead);
					}
					System.out.println("Success : content copied from "+sourcePath+"to"+destinationPath+".");
						}
				
	}

	

}
