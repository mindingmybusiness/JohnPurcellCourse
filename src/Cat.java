
public class Cat {
	
	private String name;
	public static int count = 0;
	
	
	public Cat(String name) {
		this.name = name;
		count++;
	}
	
	public static int getCount() {
		return count;
	}

}
