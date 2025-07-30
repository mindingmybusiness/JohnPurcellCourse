package basics;

public class Animals implements Describable{
	public String getDescription() {
		return this.getClass().getSimpleName();
	}
}
