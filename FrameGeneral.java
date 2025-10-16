import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.Border;

public class FrameGeneral {
	public final static String save = "save";
	final String addNotes = "addNotes";
	final String back = "back";
	
	public final static Color contentLightBlue = new Color(222,235,247);
	public final static Color borderBlue = new Color(46,117,182);
	public final static Color fontBlue = new Color(31,78,121);
	
	public final static Font titleFont = new Font("Times New Roman", Font.BOLD, 30);
	public final static Font normalFont = new Font("Times New Roman", Font.PLAIN, 24);
	
	public final static Border blueLine = BorderFactory.createLineBorder(borderBlue);
	
	public void frameBasics(JFrame frame, int x, int y) {
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(x,y); //450, 600
		frame.getContentPane().setBackground(Color.WHITE);
		frame.setVisible(true);
		frame.setResizable(false);
		frame.setLayout(null);
		frame.setTitle("Bookkeeper");
	}
	
	public boolean buttonBasics(JButton button, String text, int x, int y, int width, int height, JFrame frame) {
		
		button.setText(text);
		button.setHorizontalTextPosition(JLabel.CENTER);
		button.setBounds(x,y,width,height);
		button.setFont(normalFont);
		button.setBackground(contentLightBlue);
		button.setForeground(fontBlue);
		button.setHorizontalAlignment(JLabel.LEFT);
		button.setVisible(true);
		button.setOpaque(true);
		frame.add(button);
		return true;
		
	}
	
	public boolean labelBasics(JLabel label, String text, int x, int y, int width, int height, Color color, Font font, JFrame frame) {
		label.setText(text);
		label.setBounds(x,y,width,height);
		label.setFont(font);
		label.setBackground(color);
		label.setForeground(fontBlue);
		label.setHorizontalAlignment(JLabel.LEFT);
		label.setVisible(true);
		label.setOpaque(true);
		frame.add(label);
		return true;
	}
	
	public boolean textFieldBasics(JTextField textfield, String text, int x,int y, int width, int height, JFrame frame) {
		textfield.setText(text);
		textfield.setBounds(x,y,width, height);
		textfield.setFont(normalFont);
		textfield.setBackground(Color.white);
		textfield.setForeground(fontBlue);
		textfield.setHorizontalAlignment(JLabel.LEFT);
		textfield.setBorder(blueLine);
		textfield.setVisible(true);
		textfield.setOpaque(true);
		frame.add(textfield);
		return true;
	}

}
