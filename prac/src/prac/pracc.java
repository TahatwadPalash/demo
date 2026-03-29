package prac;

import java.util.ArrayList;
import java.util.HashMap;

public class pracc {

	public static void main(String[] args) {

		ArrayList<String> list = new ArrayList<>();

		list.add("palash");
		list.add("sudarshan");
		list.add("bhagyesh");
		list.add("aman");
		list.add("madhu");

		HashMap<String, String> map = new HashMap<>();

		/*
		 * for(String l :list) {
		 * 
		 * System.out.println("lsit " + l);
		 * 
		 * map.put(l, l); }
		 */

		for (String s : list) {
			map.put(s, s);
		}

		System.out.println("mapppppppp " + map);
		
		
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
			map.put(list.get(i), list.get(i));

		}
		System.out.println("list inserted into map " + map);

		String str[] = { "msd", "raina", "jaddu" };

		for (int i = 0; i < str.length; i++) {

			System.out.println(str[i]);
		}

		String strr = "palash tahatwad";
		for (int i = 0; i < strr.length(); i++) {
			System.out.println(strr.charAt(i));

		}

	}

}
