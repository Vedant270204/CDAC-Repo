import java.util.Arrays;

public class MyArray {

	public static void main(String[] args) {

		int [] arr= {10,50,80,70,60,20,90,40};
		
		int[] brr= {15,41,65,25,85,75,95,55};
		
		System.out.println("************Display in Original order****************");
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(brr));
		
		System.out.println("*****************Fill method**************");
		Arrays.fill(arr, 100);
		System.out.println(Arrays.toString(arr));
		
		
		System.out.println("*****************Fill some portion**************");
		Arrays.fill(brr, 2, 5, 45);
		System.out.println(Arrays.toString(brr));
		
		System.out.println("*****************Clone**************");
		System.out.println(Arrays.toString(arr.clone()));
		
		System.out.println("*****************Equality of arrays**************");
		System.out.println(Arrays.equals(arr, brr));
		
		System.out.println("*****************Sortiong specific part**************");
		Arrays.sort(brr, 1, 6);
		System.out.println(Arrays.toString(brr));
		
		
		
		
	}

}
