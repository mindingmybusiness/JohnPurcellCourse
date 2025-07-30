package enumerations;

public enum Fruit {
	APPLE("GREEN"), BANANA("YELLOW"), ORANGE("ORANGE");
	private String color;
	Fruit(String color){
		this.color = color;
	}
	
	public String toString() {
		return super.toString().toLowerCase()+"( "+ color + " )";
	}

}
