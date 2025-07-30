package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class NumberPrinter {
	
	public static void main(String[] args) {
		ArrayList<Integer> numbers = new ArrayList<Integer>();
		boolean flag = true;
		int total = 0;
		Scanner sc = new Scanner(System.in);
		while(flag) {
			System.out.println("Enter a number > ");
			String val = sc.nextLine();
			try {
				int num = Integer.parseInt(val);
				numbers.add(num);
				total += num;
				
			}catch(NumberFormatException e) {
				if(val.equals("stop")) {
					flag = false;
				}else {
					System.out.println("Invalid Number");
				}
			}
		}
		
		Collections.sort(numbers);
		numbers.forEach(System.out::println);
		System.out.println();
		System.out.printf("The average value is: %2f", ((double)total/numbers.size()));
		sc.close();
	}

}
