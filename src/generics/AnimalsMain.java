package generics;

public class AnimalsMain {
	
	public static void main(String[] args) {
		Creature creature = new Creature("Dog");
		System.out.println(creature);
		Mammal dog = new Mammal("Dog");
		System.out.println(dog);
		Cat cat = new Cat("Cat");
		System.out.println(cat);
	}

}
