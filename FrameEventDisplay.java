import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.Border;

public class FrameEventDisplay extends FrameGeneral implements ActionListener{

	private JFrame displayEventFrame = new JFrame();

	private JPanel topBarPanel = new JPanel();
	private JPanel userSectionPanel = new JPanel();

	private JLabel titleLabel = new JLabel();
	private JLabel nameLabel = new JLabel();
	private JLabel booksLabel = new JLabel();
	private JLabel seriesLabel = new JLabel();
	private JLabel dateMadeLabel = new JLabel();
	private JLabel timingLabel = new JLabel();
	
	private JButton editEventButton = new JButton();
	private JButton backButton = new JButton();
	private JButton deleteEventButton = new JButton();
	
	private JTextField nameTextField = new JTextField();
	private JTextField booksTextField = new JTextField();
	private JTextField seriesTextField = new JTextField();
	private JTextField dateMadeTextField = new JTextField();
	private JTextField timingTextField = new JTextField();
	
	private ItemEvent eventTemp;

	final String editEvent = "editevent";
	final String back = "back";
	final String deleteEvent = "deleteevent";
	
	FrameEventDisplay(ItemEvent event){
		this.eventTemp = event;
		topBarPanel.setBounds(0,0,800, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);		
		
		labelBasics(titleLabel, "Insert Event Name", 10, 0, 1000, 50, contentLightBlue, titleFont, displayEventFrame);
		labelBasics(nameLabel, "Name:", 30, 70, 150, 50, Color.white, normalFont, displayEventFrame);
		labelBasics(booksLabel, "Books:", 30, 120, 150, 50, Color.white, normalFont, displayEventFrame);
		labelBasics(seriesLabel, "Series:", 30, 170, 100, 50, Color.white, normalFont, displayEventFrame);
		labelBasics(timingLabel, "Timing:", 30, 220, 150, 50, Color.white, normalFont, displayEventFrame);
		labelBasics(dateMadeLabel, "Date Made:", 30, 270, 150, 50, Color.white, normalFont, displayEventFrame);
		
		textFieldBasics(nameTextField, event.getName(), 240, 80, 150, 30, displayEventFrame);
		textFieldBasics(booksTextField, event.getBookName(),240, 130, 150, 30, displayEventFrame);
		textFieldBasics(seriesTextField, event.getSeries(),240, 180, 150, 30, displayEventFrame);
		textFieldBasics(timingTextField, event.getTiming(),240, 230, 150, 30, displayEventFrame);
		textFieldBasics(dateMadeTextField, event.getDateMade(),240, 280, 150, 30, displayEventFrame);
		
		buttonBasics(editEventButton, "Edit Event", 200, 350, 135, 50, displayEventFrame);
		buttonBasics(backButton, "Back", 350, 350, 100, 50, displayEventFrame);
		buttonBasics(deleteEventButton, "Delete Event", 25, 350, 160, 50, displayEventFrame);
		
		editEventButton.addActionListener(this);
		backButton.addActionListener(this);
		deleteEventButton.addActionListener(this);
		editEventButton.setActionCommand(editEvent);
		backButton.setActionCommand(back);
		deleteEventButton.setActionCommand(deleteEvent);

		userSectionPanel.setBounds(0,50,800, 700);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);
		
		displayEventFrame.add(userSectionPanel);
		displayEventFrame.add(topBarPanel);
		
		frameBasics(displayEventFrame, 500, 480);
	}
	
	private void clearFrame() {
		displayEventFrame.dispose();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getActionCommand().equals(back)) {
			System.out.println(back);
			new FrameEventList();
			clearFrame();
		}
		else if(e.getActionCommand().equals(deleteEvent)) {
			System.out.println(deleteEvent);
			eventTemp.deleteFile();
			displayEventFrame.dispose();
			new FrameEventList();
		}
		else if(e.getActionCommand().equals(editEvent)) {
			System.out.println(editEvent);
			new FrameEventEdit(eventTemp);
			clearFrame();
		}
		
	}

}
