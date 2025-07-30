package basics;

public class Menu {
	
	public String[] menuItems = {
			"View Database",
			"Add new item",
			"Delete Item",
			"Quit Program"
	};
	
	public String display() {
		String value = "";
		for(int i=0;i<menuItems.length;i++) {
//			value += (i+1)+ ". "+menuItems[i]+"\n";
			value += String.format("%d. %s \n", i+1, menuItems[i]);
//			Another way of doing the same
		}
		return value;
		
	}

}
