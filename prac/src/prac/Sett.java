package prac;

import java.util.HashSet;
import java.util.List;

public class Sett {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = List.of(1, 1, 2, 3, 4, 5, 6, 7, 8);

		System.out.println(list.size());
		
		HashSet<Integer> set = new HashSet<>();

		for (Integer l : list) {
			set.add(l);

		}

		System.out.println("sett " + set);

		
		List<Integer> listt = List.of(1,1,8,8);
		
		HashSet<Integer> sett = new HashSet<>(listt);
		
		System.out.println("setttttttttt" + sett);
		
		
	}

}
