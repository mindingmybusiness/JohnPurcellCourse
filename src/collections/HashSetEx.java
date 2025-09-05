package collections;

import java.util.HashSet;

public class HashSetEx {
	
	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		set.add("apple");
		set.add("orange");
		set.add("banana");
		set.add("grape");
		set.add("melon");
		
		for(var item: set) {
			System.out.println(item);
		}
		System.out.println(set.contains("berries"));
		System.out.println(set.contains("apple"));
	}

}
