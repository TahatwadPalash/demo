package prac;

public class CommonTwoArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = { 1, 2, 3, 4, 5 };
		int b[] = { 4, 5, 6, 7, 8, 9 };

		for (int i = 0; i < a.length; i++) {
//			System.out.println(a[i]);

			for (int j = 0; j < b.length; j++) {
				// System.out.println(b[i]);
				if (a[i] == b[j]) {
					System.out.println("Common between two array " + a[i]);
				}

			}
		}

	}

}
