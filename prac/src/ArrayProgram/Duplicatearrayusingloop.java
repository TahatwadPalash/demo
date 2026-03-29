package ArrayProgram;

import java.util.HashSet;

public class Duplicatearrayusingloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = { 1, 2, 3, 4, 5, 1, 5, 2, 2 };

		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {

				if (a[i] == a[j]) {

			//		System.out.println("duplicate element " + a[i]);
				}
			}
		}

		HashSet<Integer> set = new HashSet<>();
		for (int b : a) {

			if (!set.add(b)) {
				
				System.out.println("duplicate element using set " + b);
				
			}

				//System.out.println("array  " + b);
		}
		
		System.out.println("settttttt  unique array" + set);

	}

}
