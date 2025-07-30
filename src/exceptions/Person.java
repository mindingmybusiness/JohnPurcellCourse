package exceptions;

public class Person {
	
	public void setName(String name) throws Exception {
		if(name == null) {
			throw new Exception("Name is null");
		}
		System.out.println("still in person file");
	}

}
