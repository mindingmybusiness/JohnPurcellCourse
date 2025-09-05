package collections;

import java.util.HashSet;
import java.util.Set;

public class UnionAndIntersection {
	
	public static void main(String[] args) {
		var fruits1 = new HashSet<String>(Set.of("apple", "banana", "cherry", "dragonfruit", "fig"));
		var fruits2 = new HashSet<String>(Set.of("apple","pear", "mango", "durian", "cherry"));
		
		var union = new HashSet<String>(fruits1);
		union.addAll(fruits2);
		
		union.forEach(System.out::println);
		System.out.println();
		var intersection = new HashSet<String>(fruits1);
		intersection.retainAll(fruits2);
		
		intersection.forEach(System.out::println);
		System.out.println();
		var onlyInFruits1 = new HashSet<String>(fruits1);
		onlyInFruits1.removeAll(fruits2);
		
		onlyInFruits1.forEach(System.out::println);
	}
	
	

}
