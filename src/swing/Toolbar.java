package swing;

import java.awt.Color;


import javax.swing.JButton;
import javax.swing.JToolBar;


//class ColorButtonListener implements ActionListener{
//	
//	private ColorChangeListener colorChange;
//	private Color color;
//	
//	public ColorButtonListener(ColorChangeListener colorChange,Color color ) {
//		this.colorChange = colorChange;
//		this.color = color;
//		
//	}
//	@Override
//	public void actionPerformed(ActionEvent e) {
//		colorChange.changeColor(color);
//	}
//	
//}

public class Toolbar extends JToolBar{
	
	private static final long serialVersionUID = 1L;
	private ColorChangeListener colorChanger;

	public Toolbar() {
		final JButton redButton = new JButton("Red");
		final JButton blueButton = new JButton("Blue");
		
		redButton.addActionListener(e -> colorChanger.changeColor(Color.red));
		blueButton.addActionListener(e -> colorChanger.changeColor(Color.blue));
		add(redButton);
		add(blueButton);
	}
	public void setColorChanger(ColorChangeListener colorChanger) {
		this.colorChanger = colorChanger;
	}
}
