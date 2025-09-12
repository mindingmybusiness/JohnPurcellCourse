package files;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileHandling {
	
	public static void main(String[] args) throws IOException {
		File currentDir = new File(".");
		System.out.println(currentDir.getAbsolutePath());
		System.out.println(currentDir.getCanonicalPath());
		
		for(String s: currentDir.list()) {
			System.out.println(s);
		}
		String text = "Hello\nWorld\tHow are you?";
		
		Path path = Paths.get("text.txt");
		Files.write(path, text.getBytes());
		
		String textRead = Files.readString(path);
		System.out.println(textRead);
	}

}
