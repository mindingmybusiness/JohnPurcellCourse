package basics;

import java.util.Scanner;
import java.util.stream.IntStream;

public class CommandsCheck {
	
	public static void main(String[] args) {
//		Another way of writing loops - functional programming		
//		IntStream.range(0,5).forEach(i->{
//			System.out.println(i);
//		});
		
		Scanner scanner = new Scanner(System.in);
		boolean flag = false;
		do {
			System.out.print("Enter a command: ");
			String userInput = scanner.nextLine();
			switch(userInput.toUpperCase()) {
			case "START" -> System.out.println("Starting...");
			case "STOP" -> System.out.println("Stopping...");
			case "QUIT" -> {
				System.out.println("Exiting...");
				flag = true;
			}
			default -> System.out.println("Unrecognized command");
			}
		}while(!flag);
		scanner.close();
	}
		


}
