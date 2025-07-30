package exceptions;

public class AppPerson {

	public static void main(String[] args) {
		Person person = new Person();
		try {
			person.setName(null);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("We are in app file");
	}
}
