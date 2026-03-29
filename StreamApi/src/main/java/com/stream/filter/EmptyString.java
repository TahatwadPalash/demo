package com.stream.filter;

import java.util.Arrays;
import java.util.List;

public class EmptyString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Counting Empty String
		List<String> strList = Arrays.asList("abc", "", "bcd", "", "defg", "jk");

		long countofEmptyString = strList.stream().filter(x -> x.isEmpty()).count();
		System.out.println("Count of EmptyString  " + countofEmptyString);

	}

}
