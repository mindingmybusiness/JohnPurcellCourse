package generics;

public class AnimalsMain {
	
	public static void main(String[] args) {
		Array<Cat> firstArray = new Array<Cat>(4);
		firstArray.add(new Cat("Collie"));
		firstArray.add(new Cat("German Shepherd"));
		firstArray.add(new Cat("Pomerenian"));
		firstArray.add(new Cat("Dalmyson"));
		
//		for(int i=0;i<4;i++) {
//			Cat cat = firstArray.get(i);
//			System.out.println(cat);
//		}
		System.out.println(firstArray);
	}

}
