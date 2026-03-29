package prac;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RevStringg {

	public static void main(String[] args) {

		String Str = "Palash";

		for (int i = Str.length() - 1; i >= 0; i--) {
			System.out.println(Str.charAt(i));
		}

		// =========================

		String str1 = "Palash tahatwad";
		String Srt2[] = str1.split(" ");

		for (String s : Srt2) {
			System.out.println(s);
		}

		
		// =========================

		List<String> gamesList = new ArrayList<String>();
		gamesList.add("Football");
		gamesList.add("Cricket");
		gamesList.add("Chess");
		gamesList.add("Hocky");
		System.out.println("------------Iterating by passing method reference---------------");
		
		gamesList.forEach(System.out::println);
		gamesList.forEach((gl) -> {
			System.out.println("itrating with lambda " + gl);
		});
		
		gamesList.forEach(d -> System.out.println(d));
	}

}
