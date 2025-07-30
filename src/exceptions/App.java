package exceptions;

import java.util.Scanner;

public class App {

	public static void main(String[] args){
		int c = getNumber();
		System.out.println(c + " is entered");
	}
	
	public static int getNumber() {
		
		System.out.println("Please enter a number >");
		Scanner sc = new Scanner(System.in);
		int value = 0;
		String valueInstring = sc.nextLine();
		try {
			value = Integer.parseInt(valueInstring);
		}catch(Exception e) {
			System.out.println("You entered a wrong number");
		}
		return value;
	}
}
