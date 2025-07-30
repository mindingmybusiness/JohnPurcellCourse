package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Iterators {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>(List.of(1, 2, 3, 4));
		/*
		 * The below code gives raise to concurrent Modification exception That is why
		 * we need to use Iterators for(var c: list) { list.remove(c); }
		 */

		/*
		 * for(Iterator<Integer> it = list.iterator(); it.hasNext();) { Integer ch =
		 * it.next(); System.out.println(ch); }
		 */

		for (var it = list.listIterator(); it.hasNext();) {
			Integer i = it.next();

			if (i == 2) {
				it.remove();
			} else if (i == 3) {
				it.add(10);
			} else if(i ==1) {
				it.set(100);
			}
			System.out.println(i);

		}
		System.out.println();
		list.forEach(System.out::println);
	}

}
