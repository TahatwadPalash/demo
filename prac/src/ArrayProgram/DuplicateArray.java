package ArrayProgram;

import java.util.HashSet;

public class DuplicateArray {

	public static void main(String[] args) {

		int a[] = { 1, 2, 3, 4, 5, 1, 2 };

		HashSet<Integer> set = new HashSet<>();

		for (int i = 0; i < a.length; i++) {

			if (set.add(a[i]) == false) {

				System.out.println("Duplicate element in array   " + a[i]);
			}

			set.add(a[i]);

		}

		System.out.println("unqiue array using set " + set);

	}

}
