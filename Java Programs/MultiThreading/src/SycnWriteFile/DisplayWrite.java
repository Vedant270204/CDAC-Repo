package SycnWriteFile;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class DisplayWrite implements Runnable {
	
	
	private Thread t;
	private String path;
	private int num;

	public DisplayWrite(String path, int num) {
		super();
		this.path = path;
		this.num = num;
		this.t = new Thread(this);
	}

	public Thread getT() {
		return t;
	}

	public synchronized void run() {
		FileWriter fw = null;
		File file = new File(path);

		try {
			fw=new FileWriter(path,true);
			//if (file.canWrite())
				//fw = new FileWriter(file, true);
			fw.write("Divisor of : "+num+"\n");
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				fw.write(i + " , ");
			}

		}
		fw.write("\n");
	} catch (Exception e) {
		e.printStackTrace();
	} finally {
		try {
			fw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}

}
