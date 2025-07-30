package basics;

public class MultiplicationTables {
	
	public static void main(String[] args) {
		int[][] tables = new int[12][12];
		
		for(int i=0;i<tables.length;i++) {
			for(int j=0;j<tables[i].length;j++) {
				tables[i][j] = (i+1)*(j+1);
			}
		}
		
		for(int i=0;i<tables.length;i++) {
			for(int j=0;j<tables[i].length;j++) {
				System.out.printf("%4d", tables[i][j]);
			}
			System.out.println();
		}
	}

}
