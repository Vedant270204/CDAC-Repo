import java.util.Scanner;

public class ArraySize {

	private static int i;

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array : ");
		int size=sc.nextInt();
		
		int arr[];
		arr=new int[size];
		
		System.out.println("Enter Array Elements : ");
		for(int i=0;i<size;i++)
		{
		 arr[i]=sc.nextInt();
		}
		System.out.println("Enter index Number : ");
		int index=sc.nextInt();
		
		
	try {
		if(index>size)
		{
		
			System.out.println(arr[index]);
			
		}
		else
		System.out.println("Elemnt at index is : "+arr[index]);
		
	}catch(Exception e) {
		e.printStackTrace();
		System.out.println("Index is grather tha array size");
	}
		
	}
	

}
