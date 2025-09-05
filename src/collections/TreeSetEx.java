package collections;

import java.util.TreeSet;

import constructors.Person;

public class TreeSetEx {
	
	public static void main(String[] args) {
		/*
		 * TreeSet<String> people = new TreeSet<String>(); people.add("Mary");
		 * people.add("Julie"); people.add("Martha"); people.add("Gunasekharan");
		 * 
		 * for(var person:people) { System.out.println(person); }
		 */
		TreeSet<Person> persons = new TreeSet<Person>();
		persons.add(new Person("Mary"));
		persons.add(new Person("Julie"));
		persons.add(new Person("Gunasekharan"));
		persons.add(new Person("Martha"));
		persons.add(new Person("Mukhesh"));
		
		
		
		for(var i:persons) {
			System.out.println(i);
		}
		
	}

}
