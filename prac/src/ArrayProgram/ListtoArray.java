package ArrayProgram;

import java.util.List;

public class ListtoArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Number> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9,10);

		Object[] a = list.toArray();

		System.out.println(a);

		for (Object b : a) {

			System.out.println(b);
		}

	}

}
