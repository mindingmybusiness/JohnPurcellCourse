package basics;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayExample {
	
	public static void main(String[] args) {
//		String[] animals = {"cat", "dog", "rat", "bat"};
//		
//		IntStream.range(0, animals.length).forEach(i -> {
//			System.out.println(animals[i]);
//		});
//		Arrays.stream(animals).forEach(animal ->{
//			System.out.println(animal);
//		});

		
		Scanner scanner = new Scanner(System.in);
		int[] numbers = new int[3];
//		final int sum = 0;
		int total = 0;
		int sum2 = 0;
		
		for(int i=0;i<=2;i++) {
			System.out.print("Please enter a number: ");
			numbers[i] = scanner.nextInt();
		}
		
//		for(int i=0;i<numbers.length;i++) {
//			System.out.print(numbers[i]+ " ");
//			sum += numbers[i];
//		}
//		
//		for(int value:numbers) {
//			System.out.println(value);
//			total+=value;
//		}
		
		Arrays.stream(numbers).forEach(number -> {
			System.out.println(number);
		});
		
//		System.out.println();
//		System.out.println("Sum = " + sum);
//		System.out.println();
//		System.out.println("Total = " + total);
		
		scanner.close();
				
	}

}
