package basics;

public interface DefaultRunnable extends Runnable{
	default void displayDetails() {
		System.out.println("Displaying details");
	}
	
}
