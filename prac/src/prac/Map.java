package prac;

import java.util.HashMap;

public class Map {
public static void main(String[] args) {
	HashMap<Integer, Integer> map = new HashMap<>(); 
	map.put(1, 1);
	map.put(2, 2);
	map.put(3, 3);
	map.put(4, 3);
	map.put(5, 5);
	
	
	System.out.println(map.get(1));
	
	System.out.println(map);	
	System.out.println(map.containsKey(2));
	
	System.out.println(map.size());
	
	System.out.println(map.remove(2));
	
	System.out.println(map.isEmpty());
	
	
	System.out.println(map.replace(1, 1, 10));
	
	System.out.println(map);
	
	
}
}
