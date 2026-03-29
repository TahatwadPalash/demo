package com.stream.filter;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctList {

	public static void main(String[] args) {

//		Create a List of the square of all distinct numbers

		List<Integer> numbers = Arrays.asList(9, 10, 3, 4, 7, 3, 4);
		
		numbers.stream().distinct().forEach(distinct -> System.out.println(distinct));
		
		List<Integer> Sqoflist = numbers.stream().map(sq -> sq * sq ).distinct().collect(Collectors.toList());
		
		System.out.println(Sqoflist);
		
		Integer max = numbers.stream().max(Comparator.comparing(Integer::valueOf)).get();
		
		System.out.println(max);
		
		Sqoflist.stream().sorted().forEach(s -> System.out.println(s));
		

	}

}
