import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class AcceptReadData {

	public static void main(String[] args) {
		FileReader fr=null;
		try {
			fr=new FileReader("D:\\Know-it\\JAVA\\mydata.txt");
			int i;
			try {
//				while((i=fr.read())!=-1)
//				{
//					System.out.println((char)i);
//					
//				}
				char [] arr = new char[10];
				while((i = fr.read(arr)) != -1  ) {
					
					System.out.println(new String(arr,0,i));
					//System.out.println(i);
				}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			try {
				fr.close();
			} catch (IOException e) {
				e.printStackTrace();
			}


	}

	}
}
	
	
