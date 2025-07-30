package collections;

public class ComparableWorking {
	
	public static void main(String[] args) {
		String name = "teset";
		String name2 = "preset";
		String name3 = "preset";
		
		int comparision = name.compareTo(name2);
		System.out.println(comparision);
		comparision = name2.compareTo(name);
		System.out.println(comparision);
		comparision = name2.compareTo(name3);
		System.out.println(comparision);
	}

}
