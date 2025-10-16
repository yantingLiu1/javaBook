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

public class FrameEventAdd extends FrameGeneral implements ActionListener{
	private Scanner scan = new Scanner(System.in);

	private JFrame eventAddFrame = new JFrame();
	
	private JPanel topBarPanel = new JPanel();
	private JPanel userSectionPanel = new JPanel();

	private JButton saveButton = new JButton();
	private JButton backButton = new JButton();

	private JLabel titleLabel = new JLabel();
	private JLabel nameLabel = new JLabel();
	private JLabel bookLabel = new JLabel();
	private JLabel seriesLabel = new JLabel();
	private JLabel appearanceTimeLabel = new JLabel();
	private JLabel dateAddedLabel = new JLabel();

	private JTextField nameTField = new JTextField();
	private JTextField bookTField = new JTextField();
	private JTextField seriesTField = new JTextField();
	private JTextField appearanceTimeTField = new JTextField();
	private JTextField dateAddedTField = new JTextField();
			
	final String save = "save";
	final String back = "back";
	final String name = "name";
	final String book = "book", series = "series", appearanceTime = "appearanceTime", dateAdded = "date added";
	
	FrameEventAdd(){		
		topBarPanel.setBounds(0,0,500, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);

		textFieldBasics(nameTField, "", 250, 70, 150, 50, eventAddFrame);
		textFieldBasics(bookTField, "", 250, 140, 150, 50, eventAddFrame);
		textFieldBasics(seriesTField, "", 250, 210, 150, 50, eventAddFrame);
		textFieldBasics(appearanceTimeTField, "", 250, 280, 150, 50, eventAddFrame);
		textFieldBasics(dateAddedTField, "", 250, 350, 150, 50, eventAddFrame);

		labelBasics(titleLabel, "Add event", 10, 0, 500, 50, contentLightBlue, titleFont, eventAddFrame);
		labelBasics(nameLabel, "Name", 30, 70, 500, 50, Color.WHITE, normalFont, eventAddFrame);
		labelBasics(bookLabel, "Book", 30, 140, 500, 50, Color.WHITE, normalFont, eventAddFrame);
		labelBasics(seriesLabel, "Series", 30, 210, 500, 50, Color.WHITE, normalFont, eventAddFrame);
		labelBasics(appearanceTimeLabel, "Appearance Time", 30, 280, 500, 50, Color.WHITE, normalFont, eventAddFrame);
		labelBasics(dateAddedLabel, "Date Added", 30, 350, 500, 50, Color.WHITE, normalFont, eventAddFrame);

		buttonBasics(saveButton, "Save", 195, 450, 100, 50, eventAddFrame);
		buttonBasics(backButton, "Back", 320, 450, 85, 50, eventAddFrame);

		saveButton.addActionListener(this);
		backButton.addActionListener(this);
		nameTField.addActionListener(this);
		bookTField.addActionListener(this);
		seriesTField.addActionListener(this);
		appearanceTimeTField.addActionListener(this);
		dateAddedTField.addActionListener(this);
		saveButton.setActionCommand(save);
		backButton.setActionCommand(back);
		nameTField.setActionCommand(name);
		bookTField.setActionCommand(book);
		seriesTField.setActionCommand(series);
		appearanceTimeTField.setActionCommand(appearanceTime);
		dateAddedTField.setActionCommand(dateAdded);

		userSectionPanel.setBounds(0,50,500, 700);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);

		eventAddFrame.add(userSectionPanel);
		eventAddFrame.add(topBarPanel);

		frameBasics(eventAddFrame, 450, 570);
	}

	public void eventAddFrameClose() {
		eventAddFrame.removeAll();
	}

	@Override
	public void actionPerformed(ActionEvent e) {		
		if (e.getActionCommand().equals(save)) {
			System.out.println(save);
			ItemEvent eventTemp = new ItemEvent(nameTField.getText(), bookTField.getText(), seriesTField.getText(),
												appearanceTimeTField.getText(), dateAddedTField.getText());
			eventAddFrame.dispose();
			new FrameEventList();

		}
		else if(e.getActionCommand().equals(addNotes)) {
			System.out.println(addNotes);
		}
		else if(e.getActionCommand().equals(back)) {
			System.out.println(back);
			eventAddFrame.dispose();
			new FrameEventList();
		}
	}
}
