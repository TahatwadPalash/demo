package com.stream.filter;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Sqoflistmapfilter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		List<Integer> list = List.of(1,2,3,4,5,6,7,8,9,10);
		
		List<Integer> SqofList = list.stream().map(sq -> sq * sq).collect(Collectors.toList());
		
		System.out.println("Square of List " + SqofList);
		
		List<Integer> FilterList = SqofList.stream().filter(Sq -> Sq > 4).collect(Collectors.toList());
	
		System.out.println("list greater than 4 " + FilterList);
		
		list.stream().map(sql -> sql * sql).filter(sqf -> sqf > 4).forEach((r) -> System.out.println("final outputtt " + r));
		
	}

}
