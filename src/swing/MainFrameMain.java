package swing;

import javax.swing.SwingUtilities;

public class MainFrameMain {
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() ->{
			new MainFrame("Hello World");
		});
		

		
	}

}
