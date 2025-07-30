package basics;

public class WindowMain {
	
	public static void main(String[] args) {
		Window window = new Window();
		window.setCloseButton(true);
		window.setMaximizeButton(true);
		window.setMinimizeButton(false);
		
		window.maximizeWindow();
		window.minimizeWindow();
		window.closeWindow();
	}

}
