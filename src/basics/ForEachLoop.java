
package basics;

public class ForEachLoop {
	public static void main(String[] args) {
		int[] array = new int[3];
		for(int i=0;i<array.length;i++) {
			array[i] = i+5;
		}
		for(int i=0;i<array.length;i++) {
			System.out.println(array[i]);
		}
		for(int i:array) {
			System.out.println(i);
//			System.out.println(array[i-1]);
		}
		
		
	}

}
