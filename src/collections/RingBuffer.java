package collections;

import java.util.Iterator;

public class RingBuffer<E> implements Iterable<E> {
	private int num = 0;
	private E[] array;
	private int noOfItems = 0;

	private class RingIterator implements Iterator<E> {

		private int readPosition = 0;
		private int itemsRead = 0;

		public RingIterator() {
			if (noOfItems == array.length) {
				readPosition = num;
			}
		}

		@Override
		public boolean hasNext() {

			return itemsRead < noOfItems;
		}

		@Override
		public E next() {
			++itemsRead;

			if (readPosition == array.length) {
				readPosition = 0;
			}

			return array[readPosition++];
		}

	}

	@SuppressWarnings("unchecked")
	public RingBuffer(int num) {
		array = (E[]) new Object[num];
	}

	public void add(E element) {
		array[num++] = element;

		if (num == array.length) {
			num = 0;
		}

		if (++noOfItems > array.length) {
			noOfItems = array.length;
		}
	}

	public E get(int i) {
		return array[i];
	}

	public int size() {
		return noOfItems;
	}

	@Override
	public Iterator<E> iterator() {
		// TODO Auto-generated method stub
		return new RingIterator();
	}
}
