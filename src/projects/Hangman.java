package projects;

import java.util.Scanner;

public class Hangman {
	private boolean running = true;
	private RandomWord word = new RandomWord();
	private Scanner sc = new Scanner(System.in);
	private int triesRemaining = 5;
	private char lastGuess;
	
	public void run() {
		do {
			displayWord();
			getUserInput();
			checkUserInput();
		}while(running);
	}
	
	public void displayWord() {
		System.out.println("\n Tries remaining: "+ triesRemaining);
		System.out.println("Word: " + word);
	}
	
	public void getUserInput() {
		System.out.print("Guess the letter: ");
		lastGuess = sc.next().charAt(0);
		
	}
	
	public void checkUserInput() {
		boolean isCorrect = word.addGuess(lastGuess);
		if(isCorrect) {
			if(word.isWordComplete()) {
				System.out.println("Winner!");
				System.out.println("The word is: "+ word);
				running =false;
			}
		}else {
			triesRemaining--;
			if(triesRemaining ==0) {
				System.out.println("You have lost! Try again!");
				running = false;
			}
		}
		
	}

	public void close() {
		sc.close();
	}

}
