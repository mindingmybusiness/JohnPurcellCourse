package collections.exercise;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class Exercise {

	/*
	 * Pick two large texts. Example: George Orwell, 1984 and Animal Farm.
	 * 
	 * How many *unique* words are in each of these texts?
	 * 
	 * What words are only found in 1984?
	 * What words are only found in Animal Farm?
	 * Print these out.
	 * 
	 * Print a list of all words that are found in both texts, 
	 * sorted in alphabetical order.
	 */
	
	public static void main(String[] args) throws FileNotFoundException, IOException {
		/*
		 * String text =
		 * "hi! how are you? I am doing just fine... are you going to eat that - or-not. It's very windy/rainy today; isn't it?"
		 * ;
		 * 
		 * String[] words = text.split("[^a-zA-Z]+"); for(String word:words) {
		 * if(word.length() < 2) { continue; } System.out.println(word.toLowerCase()); }
		 */
		
		var words1984 = new File("NineteenEightyFour.txt");
		var wordsAnimalFarm = new File("AnimalFarm.txt");
		
		
//		System.out.println(words1984.exists());
//		System.out.println(wordsAnimalFarm.exists());
		var set1984 = loadWords(words1984);
		var setAnimalFarm = loadWords(wordsAnimalFarm); 
		
		System.out.println("Unique words in 1984: " + set1984.size());
		System.out.println("Unique words in AnimalFarm: " + setAnimalFarm.size());
		var setOnly1984 = new TreeSet<String>(set1984);
		setOnly1984.removeAll(setAnimalFarm);
		
		
		
		
//		displayWords(setOnly1984);
//		System.out.println(setOnly1984.size());
//		System.out.println();
//		System.out.println("-------------------------------------------------------------------------------");
//		
		var setOnlyAnimalFarm = new TreeSet<String>(setAnimalFarm);
		setOnlyAnimalFarm.removeAll(set1984);
		
		System.out.println("Only in 1984: "+ setOnly1984.size());
		System.out.println("Only in Animal Farm: "+ setOnlyAnimalFarm.size());
//		System.out.println();
//		System.out.println("-------------------------------------------------------------------------------");
//
//		displayWords(setOnly1984);
//		System.out.println(setOnly1984.size());
//		System.out.println();
//		System.out.println("-------------------------------------------------------------------------------");
//		
//		
//
//		displayWords(set1984);
//		System.out.println();
//		System.out.println("-------------------------------------------------------------------------------");
//
//		displayWords(setAnimalFarm);
//		System.out.println();
//		System.out.println("-------------------------------------------------------------------------------");


		var setBoth = new TreeSet<String>(set1984);
		setBoth.retainAll(setAnimalFarm);
		System.out.println("In both books common words are: " + setBoth.size());
//		displayWords(setBoth);
	}
	
	private static void displayWords(Set<String> words) {
		int index=0;
		for(var word:words) {
			System.out.printf("%-15s", word);
			if(++index % 10 == 0) {
				System.out.println();
			}
		}
	}
	
	public static SortedSet<String> loadWords(File file) throws FileNotFoundException, IOException{
		
		TreeSet<String> wordSet = new TreeSet<String>();
		try(var br= new BufferedReader(new FileReader(file))){
			String line;
			
			while((line = br.readLine()) != null ) {
				String[] words = line.split("[^a-zA-Z]+");
				for(String word:words) {
					if(word.length()>1) {
						wordSet.add(word.toLowerCase());
					}
				}
			}
		}
		
		return wordSet;
		
	}
	
	
}
