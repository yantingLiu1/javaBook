import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class FrameCharacterAdd extends FrameGeneral implements ActionListener{
	private Scanner scan = new Scanner(System.in);

	private JFrame characterAddFrame = new JFrame();

	private JPanel topBarPanel = new JPanel();
	private JPanel userSectionPanel = new JPanel();

	private JButton saveButton = new JButton();
	private JButton backButton = new JButton();

	private JLabel titleLabel = new JLabel();
	private JLabel firstNameLabel = new JLabel();
	private JLabel lastNameLabel = new JLabel();
	private JLabel bookLabel = new JLabel();
	private JLabel seriesLabel = new JLabel();
	private JLabel dateMadeReadLabel = new JLabel();

	private JTextField lastNameTField = new JTextField();
	private JTextField firstNameTField = new JTextField();
	private JTextField bookTField = new JTextField();
	private JTextField seriesTField = new JTextField();
	private JTextField dateMadeReadTField = new JTextField();

	final String save = "save";
	final String back = "back";
	final String name = "name";
	final String author = "author";
	final String pubDate = "pubDate";
	final String startDate = "startDate";
	final String lastTimeRead = "lastTimeRead";
	final String dateMade = "dateMade";
	
	FrameCharacterAdd(){		
		topBarPanel.setBounds(0,0,500, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);

		textFieldBasics(lastNameTField, "", 250, 140, 150, 50, characterAddFrame);
		textFieldBasics(firstNameTField, "", 250, 70, 150, 50, characterAddFrame);
		textFieldBasics(bookTField, "", 250, 210, 150, 50, characterAddFrame);
		textFieldBasics(seriesTField, "", 250, 280, 150, 50, characterAddFrame);
		textFieldBasics(dateMadeReadTField, "", 250, 350, 150, 50, characterAddFrame);

		labelBasics(titleLabel, "Add Character", 10, 0, 500, 50, contentLightBlue, titleFont, characterAddFrame);
		labelBasics(firstNameLabel, "First Name", 30, 70, 500, 50, Color.WHITE, normalFont, characterAddFrame);
		labelBasics(lastNameLabel, "Last Name", 30, 140, 500, 50, Color.WHITE, normalFont, characterAddFrame);
		labelBasics(bookLabel, "Book", 30, 210, 500, 50, Color.WHITE, normalFont, characterAddFrame);
		labelBasics(seriesLabel, "Series", 30, 280, 500, 50, Color.WHITE, normalFont, characterAddFrame);
		labelBasics(dateMadeReadLabel, "Date Made", 30, 350, 500, 50, Color.WHITE, normalFont, characterAddFrame);

		buttonBasics(saveButton, "Save", 195, 450, 100, 50, characterAddFrame);
		buttonBasics(backButton, "Back", 320, 450, 85, 50, characterAddFrame);

		saveButton.addActionListener(this);
		backButton.addActionListener(this);
		firstNameTField.addActionListener(this);
		lastNameTField.addActionListener(this);
		bookTField.addActionListener(this);
		seriesTField.addActionListener(this);
		dateMadeReadTField.addActionListener(this);
		
		saveButton.setActionCommand(save);
		backButton.setActionCommand(back);
		firstNameTField.setActionCommand(name);
		lastNameTField.setActionCommand(author);
		bookTField.setActionCommand(pubDate);
		seriesTField.setActionCommand(startDate);
		dateMadeReadTField.setActionCommand(lastTimeRead);

		userSectionPanel.setBounds(0,50,500, 700);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);

		characterAddFrame.add(userSectionPanel);
		characterAddFrame.add(topBarPanel);

		frameBasics(characterAddFrame, 450, 570);
	}

	public void characterAddFrameClose() {
		characterAddFrame.removeAll();
	}

	@Override
	public void actionPerformed(ActionEvent e) {		
		if (e.getActionCommand().equals(save)) {
			System.out.println(save);
			
			ItemCharacter characterTemp = new ItemCharacter(firstNameTField.getText(), lastNameTField.getText(), bookTField.getText(), seriesTField.getText(),
															dateMadeReadTField.getText());
			
			characterAddFrame.dispose();
			new FrameCharacterList();

		}
		else if(e.getActionCommand().equals(addNotes)) {
			System.out.println(addNotes);
		}
		else if(e.getActionCommand().equals(back)) {
			System.out.println(back);
			new FrameCharacterList();
			characterAddFrame.dispose();
		}
		
	}

}
