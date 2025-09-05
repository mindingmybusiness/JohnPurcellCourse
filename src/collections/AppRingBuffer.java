package collections;

public class AppRingBuffer {
	public static void main(String[] args) {
		
		RingBuffer<Integer> rb = new RingBuffer<>(3);
		
		rb.add(1);
		rb.add(2);
		rb.add(3);
		rb.add(4);
		rb.add(5);
		rb.add(6);
		
		for(int i=0;i<rb.size();i++) {
			System.out.println(rb.get(i));
		}
		
//		for(var it = rb.iterator();it.hasNext();) {
//			System.out.println(it.next());
//		}
		
	}

}
