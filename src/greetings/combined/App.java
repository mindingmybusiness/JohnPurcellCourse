package greetings.combined;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


class Status implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Hi");
		
	}
}
class Task extends TimerTask {

	@Override
	public void run() {
		System.out.println("Hi, how are you?");
	}

}
public class App {
	
	public static void main(String[] args) {
		ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);
		executor.scheduleAtFixedRate(new Status(), 0L, 1, TimeUnit.SECONDS);
		Timer timer = new Timer();
		timer.scheduleAtFixedRate(new Task(), 0L, 1000L);
	}

}