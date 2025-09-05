package collections.exercise;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

class Person implements Comparable<Person>{
	private String name;
	
	public Person(String name) {
		this.name =  name;
	}
	
	@Override
	public String toString() {
		return this.name;
	}

	@Override
	public int hashCode() {
		return Objects.hash(name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Person other = (Person) obj;
		return Objects.equals(name, other.name);
	}

	@Override
	public int compareTo(Person other) {
		// TODO Auto-generated method stub
		return this.name.compareTo(other.name);
	}
}
public class Maps {
	
	public static void main(String[] args) {
		Map<Person, String> hashmap = new HashMap<>();
		Map<Person, String> linkedhashmap = new LinkedHashMap<>();
		Map<Person, String> treemap = new TreeMap<>();
		
		addItems(hashmap);
		System.out.println();
		addItems(linkedhashmap);
		System.out.println();
		addItems(treemap);
		
	}

	public static void addItems(Map<Person, String> map) {
		map.put(new Person("Mary"), "Philips");
		map.put(new Person("Julius"), "Ceasar");
		map.put(new Person("Jagadish"), "Bose");
		
		map.forEach((k,v)->{
			System.out.println(k + ": " + v);
		});
		
		
	}
}
