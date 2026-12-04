package demmo;

import java.util.HashMap;
import java.util.Map;

public class Student_Marks {

	public static void main(String[] args) {
		Map<Integer, Integer> map=new HashMap<Integer, Integer>();
		
		map.put(1, 98);
		map.put(2, 80);
		map.put(3, 75);
		map.put(4, 84);
		map.put(5, 99);
		
		System.out.println(map);
		
		System.out.println("Search :"+map.get(3));
		
		System.out.println("Replaced :"+map.replace(4, 92));
		
		System.out.println("Removed element "+map.remove(2));
		
		
           
	}

}
