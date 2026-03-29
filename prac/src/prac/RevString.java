package prac;

import java.lang.reflect.Array;

public class RevString {

	public static void main(String[] args) {
		String str = "palash tahatwad";
		String Rev = "";

		for (int i = str.length() - 1; i >= 0; i--) {

			Rev = Rev + str.charAt(i);
		}

		System.out.println(Rev);

		System.out.println("=============");

		char c[] = { 'p', 'a', 'l', 'a', 's', 'h' };
		for (int j = 0; j < c.length; j++) {

			System.out.println(c[j]);

		}

		
	}

}
