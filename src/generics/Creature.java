package generics;


public class Creature {
	private String name;
	public Creature(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return this.name;
	}
	
	public void feed() {
		System.out.println(this.name + " is feeding");
	}

}


class Mammal extends Creature{

	public Mammal(String name) {
		super(name);
	}
	
}
class Cat extends Mammal{

	public Cat(String name) {
		super(name);
	}
	
}
