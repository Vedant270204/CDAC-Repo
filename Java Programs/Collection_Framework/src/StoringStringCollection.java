import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StoringStringCollection {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a List Size : ");
		int size=sc.nextInt();
		
		
		
		List<String> list = new ArrayList<>(size);
		for(int i=0;i<size;i++)
		{
			list.add(sc.next());
		}
		
		System.out.println("Elements are  : "+list);
		
		System.out.println("Enter a index number to remove  : ");
		int no=sc.nextInt();
		list.remove(no);
		
		System.out.println("Elements are  : "+list);
		
		//Display numbers of elements in collection
	       System.out.println("Size of Collection : "+list.size());
	       
	       

	}

}
