package practice;

import java.util.Scanner;

public class Hangman {
	private boolean flag = true;
	private Word word = new Word();
	private Scanner sc = new Scanner(System.in);
	private char presentLetter;
	private int triesRemaining = 5;
	
	public void playGame() {
		do {
			displayWord();
			getUserInput();
			checkUserInput();
		}while(flag);

	}
	
	
	private void displayWord() {
		System.out.println("Word: "+ word);
	}

	private void checkUserInput() {
		boolean isCorrect = word.addGuess(presentLetter);
		if(isCorrect) {
			if(word.completed() && triesRemaining >0) {
				System.out.println("Winner!");
				System.out.println("The word is: "+ word);
				flag = false;
			}
		}else {
			triesRemaining--;
			if(triesRemaining == 0) {
				System.out.println("You have lost try again.");
				flag = false;
			}
		}
		
	}

	private void getUserInput() {
		System.out.println("Tries remaining: "+ triesRemaining);
		System.out.println("Guess the letter: ");
		presentLetter = sc.next().charAt(0);
	}


	public void close() {
		System.out.println("GameOver!");
		sc.close();
	}

}
