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

public class FrameEventEdit extends FrameGeneral implements ActionListener{
	
	private JFrame editEventFrame = new JFrame();
	private JFrame noteFrame = new JFrame();
	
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
	
	private ItemEvent eventTemp;
	
	final String save = "save";
	final String back = "back";
	final String name = "name";
	final String book = "book";
	final String series = "series";
	final String time = "time";
	final String dateAdded = "dateAdded";
	
	FrameEventEdit(ItemEvent event){	
		eventTemp = event;
		topBarPanel.setBounds(0,0,500, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);
		
		textFieldBasics(nameTField, event.getName(), 250, 70, 150, 50, editEventFrame);
		textFieldBasics(bookTField, event.getBookName(), 250, 140, 150, 50, editEventFrame);
		textFieldBasics(seriesTField, event.getSeries(), 250, 210, 150, 50, editEventFrame);
		textFieldBasics(appearanceTimeTField, event.getTiming(), 250, 280, 150, 50, editEventFrame);
		textFieldBasics(dateAddedTField, event.getDateMade(), 250, 350, 150, 50, editEventFrame);
		
		nameTField.setEditable(false);
		
		labelBasics(titleLabel, "Add Event", 10, 0, 500, 50, contentLightBlue, titleFont, editEventFrame);
		labelBasics(nameLabel, "Name", 30, 70, 500, 50, Color.WHITE, normalFont, editEventFrame);
		labelBasics(bookLabel, "Book", 30, 140, 500, 50, Color.WHITE, normalFont, editEventFrame);
		labelBasics(seriesLabel, "Series", 30, 210, 500, 50, Color.WHITE, normalFont, editEventFrame);
		labelBasics(appearanceTimeLabel, "Appearance Time", 30, 280, 500, 50, Color.WHITE, normalFont, editEventFrame);
		labelBasics(dateAddedLabel, "Date Added", 30, 350, 500, 50, Color.WHITE, normalFont, editEventFrame);
		
		buttonBasics(saveButton, "Save", 195, 430, 100, 50, editEventFrame);
		buttonBasics(backButton, "Back", 320, 430, 85, 50, editEventFrame);
		
		saveButton.addActionListener(this);
		backButton.addActionListener(this);
		saveButton.setActionCommand(save);
		backButton.setActionCommand(back);
		
		userSectionPanel.setBounds(0,50,500, 550);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);
		
		editEventFrame.add(userSectionPanel);
		editEventFrame.add(topBarPanel);
		
		frameBasics(editEventFrame, 450, 550);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {		
		if (e.getActionCommand().equals(save)) {
			System.out.println(save);
			eventTemp.changeObjectInformation(nameTField.getText(), bookTField.getText(), seriesTField.getText(), 
												appearanceTimeTField.getText(), dateAddedTField.getText());
			editEventFrame.dispose();
			new FrameEventDisplay(eventTemp);
		}
		else if(e.getActionCommand().equals(addNotes)) {
			System.out.println(addNotes);
		}
		else if(e.getActionCommand().equals(back)) {
			System.out.println(back);
			editEventFrame.dispose();
			new FrameEventDisplay(eventTemp);
		}
	}
	
}
