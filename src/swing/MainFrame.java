package swing;

import java.awt.BorderLayout;

import javax.swing.JFrame;

public class MainFrame extends JFrame{

	private static final long serialVersionUID = 1L;

	public MainFrame(String string) {
		super(string);
		
		final MainPanel mainPanel = new MainPanel();
		final Toolbar toolBar = new Toolbar();
//		mainPanel.changeColor(Color.blue);
		toolBar.setColorChanger(mainPanel);
		
		this.setLayout(new BorderLayout());
		add(toolBar, BorderLayout.NORTH);
		add(mainPanel, BorderLayout.CENTER);
		this.setSize(600,400);
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
	}
	
	
}
