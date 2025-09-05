package collections;

public class AppRingBuffer1 {

	public static void main(String[] args) {
		RingBuffer1 rb = new RingBuffer1(3);

		rb.add(1);
		rb.add(2);
		rb.add(3);
		rb.add(4);
		rb.add(5);
		rb.add(6);

		for (int i = 0; i < 3; i++) {
			System.out.println(rb.get(i));
		}
		System.out.println("--------------------");
		System.out.println(rb.size());
	}

}
