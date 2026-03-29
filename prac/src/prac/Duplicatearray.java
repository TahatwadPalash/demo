package prac;

import java.util.HashSet;

public class Duplicatearray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = { 1, 2, 3, 4, 5, 1, 2 };

		HashSet<Integer> dup = new HashSet<Integer>();

		for (int i = 0; i < a.length; i++) {

			if (dup.add(a[i]) == false) {

				System.out.println("duplicate value " + a[i]);
			} 
		}
		
		
		/*
		 * for (Integer s : a) { if (dup.add(s) == false) {
		 * System.out.println("Duplicate value " + s); } }
		 */

	}

}
