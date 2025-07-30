package basics;

public class Window {

	private boolean closeButton;
	private boolean minimizeButton;
	private boolean maximizeButton;

	public boolean isCloseButton() {
		return closeButton;
	}

	public boolean isMinimizeButton() {
		return minimizeButton;
	}

	public boolean isMaximizeButton() {
		return maximizeButton;
	}

	public void setCloseButton(boolean closeButton) {
		this.closeButton = closeButton;
	}

	public void setMinimizeButton(boolean minimizeButton) {
		this.minimizeButton = minimizeButton;
	}

	public void setMaximizeButton(boolean maximizeButton) {
		this.maximizeButton = maximizeButton;
	}

	public void closeWindow() {
		if (closeButton) {
			System.out.println("Closing the window");
		}
	}

	public void minimizeWindow() {
		if (minimizeButton) {
			System.out.println("Minimizing the window");
		}
	}

	public void maximizeWindow() {
		if (maximizeButton) {
			System.out.println("Maximizing the window");
		}
	}

}
