package generics;

public class AnimalsMain {
	
	public static void main(String[] args) {
//		Array<Cat> firstArray = new Array<Cat>(4);
//		firstArray.add(new Cat("Collie"));
//		firstArray.add(new Cat("German Shepherd"));
//		firstArray.add(new Cat("Pomerenian"));
//		firstArray.add(new Cat("Dalmyson"));
//		
////		for(int i=0;i<4;i++) {
////			Cat cat = firstArray.get(i);
////			System.out.println(cat);
////		}
//		System.out.println(firstArray);
//		Cat c = find(firstArray, "Collie");
//		System.out.println(c);
		
		
		Array<Mammal> mammals = new Array<>(2);
		mammals.add(new Mammal("Dog"));
		mammals.add(new Mammal("Elephant"));
		
		Array<Creature> cats = new Array<>(2);
		cats.add(new Creature("Tiddles"));
		cats.add(new Creature("Bertie"));
		
		feedAll(mammals);
		feedAll(cats);
		
	}
	
	public static void feedAll(Array<? extends Creature> mammals) {
		for(int i=0;i<mammals.size();i++) {
			Creature m = mammals.get(i);
			m.feed();
		}
	}
	
	public static <T> T find(Array<T> array, String text) {
		for(int i=0;i<array.size();i++) {
			T value = array.get(i);
			if(value.toString().equals(text)) {
				return value;
			}
		}
		
		
		return null;
		
	}
	
}
