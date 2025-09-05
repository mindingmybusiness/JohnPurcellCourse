package collections;

public class RingBuffer1 {
	
	private Object[] buffer;
	private int writePosition =0;
	private int noOfElems =0;

	public RingBuffer1(int noOfElems) {
		buffer = new Object[noOfElems];
	}
	
	public void add(Object obj) {
		buffer[writePosition++] = obj;
		if(writePosition == 3) {
			writePosition = 0;
		}
		noOfElems++;
	}
	
	public Object get(int index) {
		return buffer[index];
	}
	
	public int size() {
		if(noOfElems == 3) {
			return 3;
		}
		return noOfElems;
	}

}
