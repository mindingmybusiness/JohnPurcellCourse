package files;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WritingFiles {
	
	public static void main(String[] args) {
		String fileLoc ="test2.txt";
		try(BufferedWriter bw = new BufferedWriter(new FileWriter(fileLoc))){
			bw.write("Test1\n");
			bw.write("Test2\n");
			bw.write("Test3\n");
			bw.write("Test4");
			bw.newLine();
			bw.write("Test5");
			
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}

}
