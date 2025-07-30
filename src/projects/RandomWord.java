package projects;

import java.util.Random;

public class RandomWord {

	private String[] words = { "good", "toad", "random", "tandem", "polymorphism", "inheritance", "encapsulation", };
	private String chosenWord;
	private Random random = new Random();
	private char[] characters;

	public RandomWord() {
		chosenWord = words[random.nextInt(words.length)];
		characters = new char[chosenWord.length()];
	}

	public String toString() {
		StringBuilder text = new StringBuilder();

		for (char ch : characters) {
			text.append(ch == '\u0000' ? '_' : ch);
			text.append(' ');
		}
//		System.out.println(chosenWord);
		return text.toString();
	}

	public boolean addGuess(char c) {
		boolean flag = false;
		for (int i = 0; i < chosenWord.length(); i++) {
			if (chosenWord.charAt(i) == c) {
				characters[i] = c;
				flag =true;
			}
		}
		return flag;
	}

	public boolean isWordComplete() {
		for (int i = 0; i < characters.length; i++) {
			if (characters[i] == '\u0000') {
				return false;
			}
		}
		return true;
	}

	public boolean isExistingLetter(char ch) {
		for (int i = 0; i < chosenWord.length(); i++) {
			if (ch == chosenWord.charAt(i)) {
				return true;
			}
		}
		return false;
	}
}
