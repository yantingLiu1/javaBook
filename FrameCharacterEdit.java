import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Font;
import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.Border;

public class FrameCharacterEdit extends FrameGeneral implements ActionListener{
	
	private JFrame characterEditFrame = new JFrame();
	
	private JPanel topBarPanel = new JPanel();
	private JPanel userSectionPanel = new JPanel();
	
	private JButton saveButton = new JButton();
	private JButton backButton = new JButton();
	
	private JLabel titleLabel = new JLabel();
	private JLabel firstNameLabel = new JLabel();
	private JLabel lastNameLabel = new JLabel();
	private JLabel bookLabel = new JLabel();
	private JLabel seriesLabel = new JLabel();
	private JLabel dateMadeLabel = new JLabel();
	
	private JTextField firstNameTField = new JTextField();
	private JTextField lastNameTField = new JTextField();
	private JTextField bookTField = new JTextField();
	private JTextField seriesTField = new JTextField();
	private JTextField dateMadeTField = new JTextField();
	
	final String save = "save";
	final String addNotes = "addNotes";
	final String back = "back";
	final String image = "image";
	final String firstN = "firstname";
	final String lastN = "lastname";
	final String book = "book";
	final String series = "series";
	final String dateMade = "datemade";
	
	private ItemCharacter characterTemp;
	
	FrameCharacterEdit(ItemCharacter character){	
		characterTemp = character;
		topBarPanel.setBounds(0,0,500, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);
		
		textFieldBasics(firstNameTField,character.getFirstName(), 250, 70, 150, 50,characterEditFrame);
		textFieldBasics(lastNameTField, character.getLastName(), 250, 140, 150, 50,characterEditFrame);
		textFieldBasics(bookTField, character.getBookName(), 250, 210, 150, 50,characterEditFrame);
		textFieldBasics(seriesTField, character.getSeries(), 250, 280, 150, 50,characterEditFrame);
		textFieldBasics(dateMadeTField, character.getDateMade(), 250, 350, 150, 50,characterEditFrame);
		
		labelBasics(titleLabel, "Edit Character", 10, 0, 500, 50, contentLightBlue, titleFont,characterEditFrame);
		labelBasics(firstNameLabel, "First Name", 30, 70, 500, 50, Color.WHITE, normalFont,characterEditFrame);
		labelBasics(lastNameLabel, "Last Name", 30, 140, 500, 50, Color.WHITE, normalFont,characterEditFrame);
		labelBasics(bookLabel, "Book", 30, 210, 500, 50, Color.WHITE, normalFont,characterEditFrame);
		labelBasics(seriesLabel, "Series", 30, 280, 500, 50, Color.WHITE, normalFont,characterEditFrame);
		labelBasics(dateMadeLabel, "Date Made", 30, 350, 500, 50, Color.WHITE, normalFont,characterEditFrame);
		
		buttonBasics(saveButton, "Save", 195, 430, 100, 50,characterEditFrame);
		buttonBasics(backButton, "Back", 320, 430, 85, 50,characterEditFrame);
		
		saveButton.addActionListener(this);
		backButton.addActionListener(this);
		firstNameTField.addActionListener(this);
		lastNameTField.addActionListener(this);
		bookTField.addActionListener(this);
		seriesTField.addActionListener(this);
		dateMadeTField.addActionListener(this);
		
		saveButton.setActionCommand(save);
		backButton.setActionCommand(back);
		firstNameTField.setActionCommand(firstN);
		lastNameTField.setActionCommand(lastN);
		bookTField.setActionCommand(book);
		seriesTField.setActionCommand(series);
		dateMadeTField.setActionCommand(dateMade);
		
		userSectionPanel.setBounds(0,50,500, 600);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);
		
		characterEditFrame.add(userSectionPanel);
		characterEditFrame.add(topBarPanel);
		
		frameBasics(characterEditFrame, 450, 550);
	}

	@Override
	public void actionPerformed(ActionEvent e) {		
		if (e.getActionCommand().equals(save)) {
			System.out.println(save);
			characterTemp.changeObjectInformation(firstNameTField.getText(), lastNameTField.getText(), bookTField.getText(), seriesTField.getText(), 
													dateMadeTField.getText());		
			characterEditFrame.dispose();
			new FrameCharacterDisplay(characterTemp);
		}
		else if(e.getActionCommand().equals(addNotes)) {
			System.out.println(addNotes);
		}
		else if(e.getActionCommand().equals(back)) {
			System.out.println(back);
			characterEditFrame.dispose();
			new FrameCharacterDisplay(characterTemp);
		}
		else if(e.getActionCommand().equals(image)) {
			System.out.println(image);
		}
	}
	
	public void createNote() {
		
	}
	
}
