package eggTimer;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javax.swing.JOptionPane;

class Task1 extends TimerTask{

	@Override
	public void run() {
		System.out.println("Timer running");
	}
	
}

class Task2 implements Runnable{

	@Override
	public void run() {
		JOptionPane.showMessageDialog(null, "Egg is cooked");
//		System.out.println("Egg is cooked");
	}
	
}

public class App {

	public static void main(String[] args) {
		Timer timer = new Timer();
		timer.scheduleAtFixedRate(new Task1(), 0, 20000);
		
		
		ScheduledExecutorService status = Executors.newScheduledThreadPool(1);
		status.scheduleAtFixedRate(new Task2(), 0, 1L, TimeUnit.MINUTES);
	}

}
