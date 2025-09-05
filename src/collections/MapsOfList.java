package collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapsOfList {
	public static void main(String[] args) {
		Map<Integer, List<String>> societies = new HashMap<>();
		
		societies.put(1, new LinkedList<String>(List.of("Rakshas", "Danav", "Duryodhan")));
		societies.put(2, new LinkedList<String>(List.of("Kanya","Kumari", "Kshava")));
		
		var people = societies.get(1);
		
		for(var person:people) {
			System.out.println(person);
		}
		for(var society: societies.entrySet()) {
			var id = society.getKey();
			var human = society.getValue();
			System.out.println(id + ": "+human );
		}
		
	}
}
