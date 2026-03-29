package ArrayProgram;

public class Arrayy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = { 1, 2, 3, 4, 5 };

		System.out.println("aaaaaaaa" + a);

		for (int b : a) {
			System.out.println(b);
		}

		for (int i = 0; i < a.length; i++) {
			System.out.println("for loop " + a[i]);
		}

		System.out.println("length of array " + a.length);

		System.out.println("=======================");

		for (int i = a.length - 1; i>=0; i--) {
			System.out.println("reverse of array " + a[i]);
		}
	}

}
