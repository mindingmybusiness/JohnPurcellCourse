package files;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FilePath {
	public static void main(String[] args) {
		String fileLoc = "C:\\Users\\shubh\\Desktop\\Eclipse\\JohnPurcellCourse\\text.txt";
		System.out.println(new File(fileLoc).exists());
		
		try(BufferedReader reader = new BufferedReader(new FileReader(fileLoc))){
			String line = null;
			
			while((line = reader.readLine()) != null) {
				System.out.println(line);
			}
		}catch(FileNotFoundException e) {
			System.err.println("FileNotFound at "+fileLoc);
		}catch(IOException e) {
			System.err.println("IO exception");
		}
		
	}

}
