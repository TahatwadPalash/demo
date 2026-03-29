package com.stream.filter;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public class ArrayStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = { 1, 2, 3, 4, 5,1 ,2,6 };

		Arrays.stream(a).forEach(b -> System.out.println("asrray " + b));

		Arrays.stream(a).filter(c -> c >= 2).forEach(c -> System.out.println("cccccccccc " + c));

		Arrays.stream(a).mapToLong(s -> s).max();

		long count = Arrays.stream(a).count();

		int sum = Arrays.stream(a).sum();

		System.out.println(sum);

		System.out.println(count);

		Arrays.stream(a).map(m -> m * 2).forEach(mm -> System.out.println("mm " + mm));
		
		Arrays.stream(a).distinct().forEach(aa -> System.out.println("unique array" + aa) );
		
	//	Arrays.stream(a).sorted(Comparator.reverseOrder()).Skip(1).findfirst(1).get();

	}

}
