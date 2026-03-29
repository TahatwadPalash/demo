package prac;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class UniqueArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		int a[] = { 1, 1, 2, 2, 3, 4 };
		HashMap<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i < a.length; i++) {
		
			map.put(a[i], a[i]);
		
			
		}
		

		System.out.println("hello " + map.keySet());
		
		System.out.println(map);
		
		
	}

}
