package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Person implements Comparable<Person>{
	
	private String name;
	private Integer age;
	
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	public String getName() {
		return this.name;
	}
	
	public Integer getAge() {
		return this.age;
	}
	
	public String toString() {
		return this.name + " " + this.age;
	}

	@Override
	public int compareTo(Person o) {
		int compareName = name.compareTo(o.name);
		if(compareName == 0) {
			return age.compareTo(o.age);
		}
		return compareName;
	}
	
}

class PersonReverseAlpha implements Comparator<Person>{

	@Override
	public int compare(Person person1, Person person2) {
		int comparision = person2.getName().compareTo(person1.getName());
		if(comparision == 0) {
			return person2.getAge().compareTo(person1.getAge());
		}
		return comparision;
	}
	
}

public class ComparatorCheck {
	
	public static void main(String[] args) {
		ArrayList<Person> people = new ArrayList<Person>();
		
		people.add(new Person("Mary",  12));
		people.add(new Person("John",  32));
		people.add(new Person("Mary",  83));
		people.add(new Person("Joe",  10));
		people.add(new Person("Pip",  90));
		people.add(new Person("Joe",  45));
		people.add(new Person("Mary",  55));
		people.add(new Person("Pip",  60));
		people.add(new Person("John",  84));
		people.add(new Person("John", 67));
		
		Collections.sort(people, new PersonReverseAlpha());
		people.forEach(System.out::println);
		
	}
	

}
