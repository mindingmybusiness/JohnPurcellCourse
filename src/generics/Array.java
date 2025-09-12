package generics;

public class Array<E> {
	private E[] array;
	private int position =0;
	
	@SuppressWarnings("unchecked")
	public Array(int size) {
		array = (E[])new Object[size];
	}
	
	public void add(E e) {
		if(position == array.length) {
			throw new ArrayIndexOutOfBoundsException();
		}
		array[position++] = e;
	}
	
	public E get(int element) {
			return array[element];
	}
	
	
	public String toString() {
		StringBuilder sb = new StringBuilder();
		for(var elem:array) {
			sb.append(elem.toString());
			sb.append(" ");
		}
		
		return sb.toString();
	}
	
	public int size() {
		return this.array.length;
	}
	
	
}
