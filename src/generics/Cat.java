package generics;


public class Cat {
	private String name;
	public Cat(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return this.name;
	}
}

class Mammal extends Cat{

	public Mammal(String name) {
		super(name);
	}
	
}
//class Cat extends Mammal{
//
//	public Cat(String name) {
//		super(name);
//	}
//	
//}
