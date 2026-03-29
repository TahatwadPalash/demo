package com.stream.filter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringUpperCaseJoin {

	public static void main(String[] args) {

//Convert String to uppercase and Join them with coma

		
		List<String> CountryList = Arrays.asList("USA", "Japan", "France", "Germany", "Italy", "U.K.","Canada");
		
	    List<String> collect = CountryList.stream().map(str -> str.toUpperCase()).collect(Collectors.toList());
	    
	    System.out.println(collect);
	    
	    String JoinCollect = collect.stream().collect(Collectors.joining(","));
	    
	    System.out.println(JoinCollect);
		
               
	}

}
