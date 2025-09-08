package generics;

public class Wrapper<E> {
	
	private E anyObject;
	
	public void set(E obj) {
		this.anyObject = obj;
	}
	
	public E get() {
		return this.anyObject;
	}

}
