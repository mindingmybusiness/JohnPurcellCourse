package collections;

import java.util.ArrayList;

public class AL {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(7);
		list.add(123);
		list.add(5);
		System.out.println(list.get(0));
		
		for(Integer n:list) {
			System.out.println(n);
		}
		
		for(int i=0;i<list.size();i++) {
			Integer n = list.get(i);
			System.out.println(i+" : "+ n);
		}
		
		list.forEach(System.out::println);
		
		list.forEach(e->{
			System.out.println(e);
		});
	
	}

}
