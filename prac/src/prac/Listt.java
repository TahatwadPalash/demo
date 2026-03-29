package prac;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Listt {

	public static void main(String[] args) {
		List<Integer> list = List.of(1, 2);
		System.out.println(list);

		ArrayList<Integer> list1 = new ArrayList<>();
		list1.add(1);
		list1.add(2);
		list1.add(3);
		list1.add(4);
		list1.add(5);
		list1.add(6);
		list1.add(7);
		list1.add(8);
		list1.add(9);
		list1.add(10);

		
		ArrayList<Integer> EvenList = new ArrayList<>();
		
		for (Integer l : list1) {

			if (l % 2 == 0) {
				
				EvenList.add(l);
				System.out.println("even " + l);
				
			}
		}
		
		EvenList.forEach(El -> System.out.println("Evennnn List" + El));

		System.out.println("even " + EvenList);
		
		List<Integer> collect = list1.stream().filter(e -> e >= 4).collect(Collectors.toList());
		System.out.println("Collect " + collect);

		
		List<Integer> od = list1.stream().filter(odd -> odd % 2 != 0).collect(Collectors.toList());
	
		System.out.println("odd " + od);
	}

}
