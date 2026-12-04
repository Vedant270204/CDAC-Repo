package demoo;

public class MyClass<T> {
	T value;

	public T getValue() {
		return value;
	}

	public void setValue(T value) {
		this.value = value;
	}
	
	
 public static<T> void printArray( T arr[])
 {
	 for(T n:arr)
	 {
		 System.out.println(n);
	 }
	 
 }
 public static<T> void searchArray(T arr[],T key)
 {
	 int flag=0;
	 for(T a:arr)
	 {
		 if(a==key)
			 flag=1;
			 		 
	 }
	 if(flag==0)
		 System.out.println(" Element is not present");
	 else
		 System.out.println( " Element is  present");
 }
	
 public static<T extends Comparable> void sort(T[] arr)
   {
	 
	   for(int i=0;i<arr.length;i++)
	   {
		   for(int j=i+1;j<arr.length;j++)
		   {
			   if(arr[i].compareTo(arr[j])>0)
			   {
				   T obj=arr[i];
				   arr[i]=arr[j];
				   arr[j]=obj;
			   }
		   }
	   }
   }
	
}
