package basics;

import java.util.Scanner;

public class Passwords {
	
	public static void main(String[] args) {
		final String PASSWORD = "hello";
		boolean flag = false;
		Scanner scanner = new Scanner(System.in);
		String userPassword = "";
		int count =0;
		do{
			count++;
			System.out.print("Please enter the password: ");
			userPassword = scanner.nextLine();
			
			if((userPassword.equals(PASSWORD))){
				System.out.println("Access granted.");
				break;
			}else {
				System.out.println("Incorrect Password");
			}
			if(count ==3) {
				flag = true;
				System.out.println("Access Denied");
			}
		}while(!flag);
		
		//Instead we can use a for loop so that we can keep count
		
		
		scanner.close();
		
		}
}
