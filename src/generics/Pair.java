package generics;

public class Pair<T, S> {
	private T value1;
	private S value2;
	
	public Pair(T value1, S value2) {
		this.value1 = value1;
		this.value2 = value2;
	}
	
	public T getT() {
		return this.value1;
	}
	public S getS() {
		return this.value2;
	}
	
	@Override
	public String toString(){
		return this.value1.toString()+", "+ this.value2.toString();
	}
}
