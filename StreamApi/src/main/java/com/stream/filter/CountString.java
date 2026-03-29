package com.stream.filter;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CountString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Count String whose length is more than three

		List<String> list = List.of("palash","abc","Aditya","bcd","pratik","panakj");
		
		List<String> collectString = list.stream().filter(s -> s.length()>3).collect(Collectors.toList());
		
		long count = collectString.stream().count();
		
		System.out.println(count);

		//in one line
		
		list.stream().filter(l -> l.length()>3).forEach(ll -> System.out.println(ll));
		
		long count2 = list.stream().filter(l -> l.length()>3).count();
		
		System.out.println(count2);
	}

}
