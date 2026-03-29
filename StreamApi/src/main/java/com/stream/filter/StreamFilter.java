package com.stream.filter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class StreamFilter {

	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);
		list.add(6);
		list.add(7);
		list.add(2);

//		
//		List<Integer> listt = List.of(1,2,3,4,5,6,7,8,9,10);

		
		OptionalDouble max2 = list.stream().mapToDouble(m -> m).max();
		
		System.out.println("maxxxx " + max2);
		
		System.out.println(list);
		
		list.forEach(f -> System.out.println("ffffffffffff" + f));
		
		list.forEach(l -> {System.out.println("With Foreach "  + l);});
	
		List<Integer> Filterlist = list.stream().filter(FilterList -> FilterList <= 2).collect(Collectors.toList());
		
		System.out.println(Filterlist);
		
		Filterlist.forEach((FL) -> {
			System.out.println(FL);
		});
		
		list.stream().filter(FilterList -> FilterList <= 2).forEach((listt) -> System.out.println("lllll "  +  listt));
		
		list.stream().limit(2).forEach(l-> System.out.println("lll " + l));
		
		Integer max = list.stream().max(Comparator.comparing(Integer::valueOf)).get();
		System.out.println(max);
		
		
		Integer min = list.stream().min(Comparator.comparing(Integer::valueOf)).get();
		System.out.println(min);
		
		list.stream().sorted().forEach(s -> System.out.println("sss" + s));
		
		list.stream().map(m -> m*2).forEach(mm -> System.out.println("map" + mm));
		
		long count = list.stream().count();
		
		System.out.println("count " + count);
	
		
		
		
		
		
	}

}