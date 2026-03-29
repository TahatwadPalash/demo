package prac;

import java.util.HashMap;
import java.util.List;

public class arraymap {

	public static void main(String[] args) {

		int a[] = { 1, 1, 2, 2, 3, 4 };

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

		for (int i = 0; i < a.length; i++) {
			map.put(a[i], a[i]);

		}

		for (Integer i : a) {
			System.out.println("array " + i);
		}

		System.out.println("array to map " + map);

		// ----------------------------

		List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8);

		HashMap<Integer, Integer> map1 = new HashMap<Integer, Integer>();
		
		

		for (Integer m : list) {

			map1.put(m, m);

		}
		System.out.println("list to map " + map1);

	}

}
