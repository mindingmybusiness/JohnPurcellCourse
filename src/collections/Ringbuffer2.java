package collections;

import java.util.Iterator;

public class Ringbuffer2<E> implements Iterable<E> {
	private E[] items;
	private int writePosition =0;
	private int numberOfItems =0;
	private int size = 0;
	@SuppressWarnings("unchecked")
	public Ringbuffer2(int size) {
		items = (E[]) new Object[size];
		this.size = size;
		
	}
	
	@SuppressWarnings({ "hiding", "unused" })
	private class RingIterator implements Iterator<E>{
		private int readPosition = 0;
		private int itemsRead =0;
		
		public RingIterator(){
			if(numberOfItems == items.length) {
				readPosition = writePosition;
			}
		}
		@Override
		public boolean hasNext() {
			return itemsRead < numberOfItems;
		}

		@SuppressWarnings("unchecked")
		@Override
		public E next() {
			itemsRead++;
			if(readPosition == items.length) {
				readPosition =0;
			}
			return (E) items[readPosition++];
		}
		
	}
	
	public void add(E element) {
		items[writePosition] = element;
		writePosition++;
		numberOfItems++;
		
		
		if(writePosition == this.size) {
			writePosition =0;
		}
		if(numberOfItems > this.size ) {
			numberOfItems = items.length;
		}
	}
	
	public E get(int index) {
		return items[index];
	}
	
	public int size() {
		return numberOfItems;
	}

	@Override
	public Iterator<E> iterator() {
		return new RingIterator();
	}
	

}

