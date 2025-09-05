package constructors;

import java.util.Objects;

public class Person implements Comparable<Person> {
	private static final String NO_NAME= "No Name";
	private String name;
	private int age;
	
	@Override
	public int hashCode() {
		return Objects.hash(age, name);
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
		return age == other.age && Objects.equals(name, other.name);
	}

	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public Person(String name) {
		this(name,0);
	}
	public Person(int age) {
		this(NO_NAME,age);
	}
	
	public Person() {
		this(NO_NAME,0);
	}
	
	@Override
	public String toString() {
		return "name: "+ this.name + " age: " + this.age;
	}

	@Override
	public int compareTo(Person other) {
		return this.name.compareTo(other.name);
	}
}


