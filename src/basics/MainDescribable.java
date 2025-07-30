package basics;

public class MainDescribable {
	
	public static void main(String[] args) {
		Describable[] objs = {new Person(), new Animals()};
		for(var obj:objs) {
			System.out.println(obj.getDescription());
		}
	}

}
