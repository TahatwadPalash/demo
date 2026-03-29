package com.stream.filter;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.OptionalDouble;

public class SumofEvenNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = List.of(11,12,1,2,3,4,5,6,7,8,9,10);
		int sum = list.stream().mapToInt(s -> s).sum();
		System.out.println(sum);
	 
		int sumofevenno = list.stream().filter(e -> e%2==0).mapToInt(s ->s).sum();
		System.out.println(sumofevenno);
		
		OptionalDouble average = list.stream().mapToDouble(a -> a).average();
		System.out.println(average);
		
		IntSummaryStatistics summaryStatistics = list.stream().mapToInt(summary -> summary).summaryStatistics();
		System.out.println(summaryStatistics);
		
		list.stream().sorted().forEach(ss -> System.out.println(ss));
		
		
		
	
	
	}
	
	

}
