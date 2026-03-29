package ArrayProgram;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class RemoveElementArray {

	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 5, 1, 2 };

		// using hash set

		HashSet<Integer> set = new HashSet<>();

		for (int i = 0; i < a.length; i++) {

			set.add(a[i]);
		}

		System.out.println("Remove duplicate from array using hash set " + set);

		// using hashMap

		HashMap<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i < a.length; i++) {

			map.put(a[i], a[i]);

		}

		System.out.println("Remove duplicate from array using hash map " + map);

		// using hashMap

		Arrays.stream(a).distinct().forEach(u -> System.out.println("using java 8 " + u));
		
		
	
		
	

	}
}