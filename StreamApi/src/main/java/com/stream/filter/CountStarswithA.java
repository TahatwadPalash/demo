
package com.stream.filter;

import java.util.Arrays;
import java.util.List;

public class CountStarswithA {

	public static void main(String[] args) {

		// Java 8 Filter Example 3: Count number of String which starts with "a"

		List<String> list = List.of("Palash", "Aditya", "pankaj", "pratik", "Askash");

		Long count = list.stream().filter(s -> s.startsWith("A")).count();
		
		System.out.println(count);
		
		//Remove all empty Strings from List

	List<String> asList = Arrays.asList("Palash","",  "Aditya","", "pankaj", "", "pratik","", "Askash");
	long EmptyCount = asList.stream().filter(s -> s.isEmpty()).count();
	System.out.println(EmptyCount);
	asList.stream().filter(s -> !s.isEmpty()).forEach(s -> System.out.println(s));
	
	}

}
