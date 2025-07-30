package basics;

public class MenuMain {
	
	public static void main(String[] args) {
		Menu menu = new Menu();
		
		String items = menu.display();
		System.out.println(items);
	}

}
