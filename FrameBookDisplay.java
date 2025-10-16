import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FrameBookDisplay extends FrameGeneral implements ActionListener{
	
	private JFrame displayBookFrame = new JFrame();
	
	private JPanel topBarPanel = new JPanel();
	private JPanel userSectionPanel = new JPanel();
	
	private JLabel titleLabel = new JLabel();
	private JLabel nameLabel = new JLabel();
	private JLabel authorLabel = new JLabel();
	private JLabel seriesLabel = new JLabel();
	private JLabel pubDateLabel = new JLabel();
	private JLabel lastReadLabel = new JLabel();
	private JLabel dateMadeLabel = new JLabel();
	
	private JButton editBookButton = new JButton();
	private JButton backButton = new JButton();
	private JButton deleteBookButton = new JButton();
	
	private JTextField nameTextField = new JTextField();
	private JTextField authorTextField = new JTextField();
	private JTextField pubDateTextField = new JTextField();
	private JTextField seriesTextField = new JTextField();
	private JTextField lastReadTextField = new JTextField();
	private JTextField dateMadeTextField = new JTextField();
	
	final String editBook = "editbook";
	final String back = "back";
	final String deleteBook = "deletebook";
	
	private ItemBook bookTemp;
	
	FrameBookDisplay(ItemBook book){
		
		bookTemp = book;
		
		topBarPanel.setBounds(0,0,800, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);		
		
		userSectionPanel.setBounds(0,50,800, 700);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);
		
		labelBasics(titleLabel, book.getName(), 10, 0, 500, 50, contentLightBlue, titleFont,displayBookFrame );
		labelBasics(nameLabel, "Name:", 30, 70, 100, 50, Color.white, normalFont,displayBookFrame);
		labelBasics(authorLabel, "Author/s:", 30, 120, 100, 50, Color.white, normalFont,displayBookFrame);
		labelBasics(seriesLabel, "Series:", 30, 170, 150, 50, Color.white, normalFont,displayBookFrame);
		labelBasics(pubDateLabel, "Publication Date:", 30, 220, 200, 50, Color.white, normalFont,displayBookFrame);
		labelBasics(lastReadLabel, "Last Time Read:", 30, 270, 170, 50, Color.white, normalFont,displayBookFrame);
		labelBasics(dateMadeLabel, "Date Made:", 30, 320, 130, 50, Color.white, normalFont,displayBookFrame);
		
		textFieldBasics(nameTextField, book.getName(), 240, 80, 150, 30,displayBookFrame);
		textFieldBasics(authorTextField, book.getAuthor(), 240, 130, 150, 30,displayBookFrame);
		textFieldBasics(pubDateTextField, book.getPubDate(), 240, 180, 150, 30,displayBookFrame);
		textFieldBasics(seriesTextField, book.getSeries(), 240, 230, 150, 30,displayBookFrame);
		textFieldBasics(lastReadTextField, book.getLastDate(), 240, 280, 150, 30,displayBookFrame);
		textFieldBasics(dateMadeTextField, book.getDateMade(), 240, 330, 150, 30,displayBookFrame);
		
		nameTextField.setEditable(false);
		authorTextField.setEditable(false);
		pubDateTextField.setEditable(false);
		seriesTextField.setEditable(false);
		lastReadTextField.setEditable(false);
		dateMadeTextField.setEditable(false);		
		
		buttonBasics(editBookButton, "Edit Book", 175, 440, 135, 50,displayBookFrame);
		buttonBasics(backButton, "Back", 320, 440, 100, 50,displayBookFrame);
		buttonBasics(deleteBookButton, "Delete Book", 10, 440, 155, 50,displayBookFrame);
		
		editBookButton.addActionListener(this);
		backButton.addActionListener(this);
		deleteBookButton.addActionListener(this);
		editBookButton.setActionCommand(editBook);
		backButton.setActionCommand(back);
		deleteBookButton.setActionCommand(deleteBook);
		
		displayBookFrame.add(userSectionPanel);
		displayBookFrame.add(topBarPanel);
	
		frameBasics(displayBookFrame, 445, 550);
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getActionCommand().equals(back)) {
			System.out.println(back);
			displayBookFrame.dispose();
			new FrameBookList();
		}
		else if(e.getActionCommand().equals(deleteBook)) {
			System.out.println(deleteBook);
			bookTemp.deleteFile();
			displayBookFrame.dispose();
			new FrameBookList();
		}
		else if(e.getActionCommand().equals(editBook)) {
			System.out.println(editBook);
			displayBookFrame.dispose();
			new FrameBookEdit(bookTemp);
		}
		
	}
	
}
