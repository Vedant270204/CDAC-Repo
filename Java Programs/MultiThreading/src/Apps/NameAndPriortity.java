package Apps;

public class  NameAndPriortity {

	public static void main(String[] args) {
		Thread t = Thread.currentThread();
		
		System.out.println("Name of Default Thread :"+t.getName());
		System.out.println("Priority of Default Thread :"+t.getPriority());
		
	}

}
