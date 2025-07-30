package basics;

public class Person implements Describable {

	public String getDescription() {
		return this.getClass().getSimpleName();
	}
}
