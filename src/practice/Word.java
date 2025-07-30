package practice;

import java.util.Random;

public class Word {
	
	private Random random = new Random();
	private String chosenWord;
	private char[] characters;
	
	private String[] words = {
			"good",
			"bad",
			"ugly",
			"selfish",
			"jellyfish",
			"moron",
			"literature",
			"finally",
	};

	public Word() {
		chosenWord = words[random.nextInt(7)];
		characters = new char[chosenWord.length()];
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		System.out.println(chosenWord);
		for(char ch:characters) {
			sb.append((ch == '\u0000'? '_': ch));
		}
		sb.append(' ');
		return sb.toString();
	}

	public boolean addGuess(char presentLetter) {
		boolean flag = false;
		for(int i=0;i<chosenWord.length();i++) {
			if (chosenWord.charAt(i) == presentLetter) {
				characters[i] = presentLetter;
				flag = true;
			}
		}
		return flag;
	}

	public boolean completed() {
		for(char ch:characters) {
			if(ch == '\u0000') {
				return false;
			}
		}
		return true;
	}

	
	
	

}
