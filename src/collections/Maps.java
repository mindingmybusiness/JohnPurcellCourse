package collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Maps {

	public static void main(String[] args) {
		HashMap<Integer, String> months = new HashMap<>(Map.of(3, "Mar", 4, "Apr"));
		months.put(1, "Jan");
		months.put(2, "Feb");

		months.forEach((k, v) -> {
			System.out.println(k + ": " + v);
		});
		System.out.println("-----------------------------------------");
		//@formatter:off
		HashMap<Integer, String> months1 = new HashMap<>(Map.ofEntries(
				Map.entry(5, "May"),
				Map.entry(6, "Jun"), 
				Map.entry(7, "Jul")));
		//@formatter:on

		months1.forEach((k, v) -> {
			System.out.println(k + ": " + v);
		});
		System.out.println("-------------------------");
		for(var entry: months1.entrySet()) {
			var key = entry.getKey();
			var val = entry.getValue();
			System.out.println(key + ": "+ val);
		}
		System.out.println("-------------------------------");
		for(var key: months.keySet()) {
			System.out.println(months.get(key));
		}
		System.out.println("-------------------------------");
		
//		var iterator = months.entrySet().iterator();
		Iterator<Map.Entry<Integer,String>> iterator = months.entrySet().iterator();

		while(iterator.hasNext()) {
			var entry = iterator.next();
			var key = entry.getKey();
			var val = entry.getValue();
			System.out.println(key + ": "+ val);
		}

	}

}
