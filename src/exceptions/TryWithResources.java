package exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TryWithResources {

	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in)){
			System.out.println("Enter any integer > ");
			int value = sc.nextInt();
			System.out.println("Value: "+value);
		}catch(InputMismatchException e) {
			System.out.println(e.getMessage());
		}
	}
}
