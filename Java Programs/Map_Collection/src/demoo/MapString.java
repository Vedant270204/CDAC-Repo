package demoo;

import java.util.HashMap;
import java.util.Map;

public class MapString {
	
	public static void main(String[] args) {
		
		Map<Integer, String> map = new HashMap<Integer, String>();
		
		map.put(1, "Mayur");
		map.put(2, "Vedant");
		map.put(3, "Shahu");
		map.put(4, "Aatharva");
		map.put(5, "Eeshan");
		map.put(6, "Yash");
		map.put(7, "Sushmit");
		
		System.out.println(map);
		
		System.out.println("Element at that key : "+map.get(3));
		
		
		
	}

}
