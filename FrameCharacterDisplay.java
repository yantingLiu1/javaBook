import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FrameCharacterDisplay extends FrameGeneral implements ActionListener{

	private JFrame displayCharacterFrame = new JFrame();
	
	private JPanel topBarPanel = new JPanel();
	private JPanel userSectionPanel = new JPanel();
	
	private JLabel titleLabel = new JLabel();
	private JLabel firstNameLabel = new JLabel();
	private JLabel lastNameLabel = new JLabel();
	private JLabel booksLabel = new JLabel();
	private JLabel seriesLabel = new JLabel();
	private JLabel dateMadeLabel = new JLabel();
	
	private JButton editCharacterButton = new JButton();
	private JButton backButton = new JButton();
	private JButton deleteCharacterButton = new JButton();
	
	private JTextField firstNameTextField = new JTextField();
	private JTextField lastNameTextField = new JTextField();
	private JTextField booksTextField = new JTextField();
	private JTextField seriesTextField = new JTextField();
	private JTextField dateMadeTextField = new JTextField();
	
	private ItemCharacter characterTemp;
	
	final String editCharacter = "editcharacter";
	final String back = "back";
	final String deleteCharacter = "deletecharacter";
	
	FrameCharacterDisplay(ItemCharacter character){
		
		characterTemp = character;
		
		topBarPanel.setBounds(0,0,800, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);		
		
		labelBasics(titleLabel, character.getFirstName() + " " + character.getLastName(), 10, 0, 1000, 50, contentLightBlue, titleFont, displayCharacterFrame);
		labelBasics(firstNameLabel, "First Name:", 30, 70, 150, 50, Color.white, normalFont, displayCharacterFrame);
		labelBasics(lastNameLabel, "Last Name:", 30, 120, 150, 50, Color.white, normalFont, displayCharacterFrame);
		labelBasics(booksLabel, "Books:", 30, 170, 150, 50, Color.white, normalFont, displayCharacterFrame);
		labelBasics(seriesLabel, "Series:", 30, 220, 100, 50, Color.white, normalFont, displayCharacterFrame);
		labelBasics(dateMadeLabel, "Date Made:", 30, 270, 150, 50, Color.white, normalFont, displayCharacterFrame);
		
		textFieldBasics(firstNameTextField, character.getFirstName(), 240, 80, 150, 30, displayCharacterFrame);
		System.out.println(character.getFirstName());
		textFieldBasics(lastNameTextField, character.getLastName(), 240, 130, 150, 30, displayCharacterFrame);
		textFieldBasics(booksTextField, character.getBookName(), 240, 180, 150, 30, displayCharacterFrame);
		textFieldBasics(seriesTextField, character.getSeries(), 240, 230, 150, 30, displayCharacterFrame);
		textFieldBasics(dateMadeTextField, character.getDateMade(), 240, 280, 150, 30, displayCharacterFrame);
		
		firstNameTextField.setEditable(false);
		lastNameTextField.setEditable(false);
		booksTextField.setEditable(false);
		seriesTextField.setEditable(false);
		dateMadeTextField.setEditable(false);
		
		buttonBasics(editCharacterButton, "Edit Character", 255, 350, 175, 50, displayCharacterFrame);
		buttonBasics(backButton, "Back", 200, 415, 100, 50, displayCharacterFrame);
		buttonBasics(deleteCharacterButton, "Delete Character", 30, 350, 205, 50, displayCharacterFrame);
		
		editCharacterButton.addActionListener(this);
		backButton.addActionListener(this);
		deleteCharacterButton.addActionListener(this);
		editCharacterButton.setActionCommand(editCharacter);
		backButton.setActionCommand(back);
		deleteCharacterButton.setActionCommand(deleteCharacter);
		
		userSectionPanel.setBounds(0,50,800, 700);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);
		
		displayCharacterFrame.add(topBarPanel);
		displayCharacterFrame.add(userSectionPanel);
		
		frameBasics(displayCharacterFrame,480,520);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getActionCommand().equals(editCharacter)) {
			System.out.println(editCharacter);
			new FrameCharacterEdit(characterTemp);
			displayCharacterFrame.dispose();
		}
		else if(e.getActionCommand().equals(back)) {
			System.out.println(back);
			new FrameCharacterList();
			displayCharacterFrame.dispose();
		}
		else if(e.getActionCommand().equals(deleteCharacter)) {
			System.out.println(deleteCharacter);
			characterTemp.deleteFile();
			new FrameCharacterList();
			displayCharacterFrame.dispose();
		}
		
	}
}
