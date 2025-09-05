package collections;

public class AppringBuffer2 {
	
	public static void main(String[] args) {
		Ringbuffer2<Integer> ring = new Ringbuffer2<>(4);
		
		ring.add(1);
		ring.add(2);
		ring.add(3);
		ring.add(4);
		ring.add(5);
//		ring.add(6);
//		ring.add(7);
//		ring.add(8);
		
		/*
		 * for(int i=0;i<ring.size();i++) { System.out.println(ring.get(i)); }
		 * 
		 * System.out.println("----------------"); System.out.println(ring.size());
		 */	
	
		/*
		 * for(var it = ring.iterator();it.hasNext(); ) { System.out.println(it.next());
		 * }
		 */
		for(var n: ring) {
			System.out.println(n);
		}

}}
