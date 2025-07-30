package collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class TimeComplexity {
	
	public static void main(String[] args) {
		
		List<Integer> numbers = new LinkedList<Integer>();
		long startTime = System.currentTimeMillis();
		for(int i=0;i<=1000000;i++) {
			numbers.add(i);
		}
		long endTime = System.currentTimeMillis();
		System.out.println(endTime-startTime);
	}

}
