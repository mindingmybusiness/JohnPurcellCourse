package collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListOfSet {
	
	public static void main(String[] args) {
		List<Set<String>> exercises = new ArrayList<>();
		exercises.add(new HashSet(Set.of("pushups","pullups","plank")));
		exercises.add(new HashSet(Set.of("squats", "calfraises", "lunges")));
		
		for(var other: exercises) {
			for(var exercise: other) {
				System.out.print(exercise);
				System.out.print(" ");
			}
			System.out.println();
		}
		
		System.out.println("------------------------------------------");
		Set<String> exercise = exercises.get(0);
		for(var exer: exercise) {
			System.out.print(exer);
			System.out.print(" ");
		}
	}

}
