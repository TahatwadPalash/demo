package com.stream.Student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StudentMainClass {

	public static void main(String[] args) {

		List<Student> lt = new ArrayList<Student>();
		
		
		Map<Integer, String> map = new HashMap<>();
		
		
		Set<Student> set = new HashSet();

		lt.add(new Student(1, "Geeks", 1));
		lt.add(new Student(2, "For", 2));
		lt.add(new Student(2, "For", 4));
		lt.add(new Student(3, "Geeks", 3));

		for (Student s : lt) {
			System.out.println("infooo " + s.getStudId() + " " + s.getStudName());
			
			map.put(s.getStudId(), s.getStudName());
			
			set.add(s);

		}

		for (Student s : set) {
			System.out.println("setttt " + s.StudId);
		}

		lt.stream().filter(sid -> sid.getStudId() == 1).forEach(mm -> System.out.println("map " + mm.StudName));
		
		System.out.println("mappppp " + map);

		// list.stream.filte(emp -> emp.getDepartment() == "Admin
		// Department").map(salary -> salary +
		// salary).sorted(comparator.reverseOrder()).collect(collectors.tolist());

		lt.stream().filter(s -> s.getStudName() == "For").forEach(s -> System.out.println("collect id " + s.StudId));

		List<Integer> collect = lt.stream().filter(std -> std.getStudName() == "For").map(ss -> ss.marks * 2).collect(Collectors.toList());
	
		System.out.println("collect " + collect);
	}

}
