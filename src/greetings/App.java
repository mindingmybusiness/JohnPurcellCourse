package greetings;

import java.util.Timer;
import java.util.TimerTask;

class Task extends TimerTask {

	@Override
	public void run() {
		System.out.println("Hi, how are you?");
	}

}

public class App {

	public static void main(String[] args) {
		Timer timer = new Timer();
		timer.scheduleAtFixedRate(new Task(), 0L, 1000L);
	}

}
