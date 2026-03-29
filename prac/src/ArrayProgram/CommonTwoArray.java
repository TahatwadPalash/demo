package ArrayProgram;

public class CommonTwoArray {

	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 5, 1, 2, 6 };
		int b[] = { 1, 2, 3, 4, 5, 1, 2 };

		for (int i = 0; i < a.length; i++) {

			for (int j = 0; j < b.length; j++) {

				if (a[i] == b[j]) {

					System.out.println("Common array " + a[i]);
					break;

				}

			}

		}

	}

}
