package constructors;

public class Person {
	private static final String NO_NAME= "No Name";
	private String name;
	private int age;
	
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
}


