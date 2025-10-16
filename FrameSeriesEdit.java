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

public class FrameSeriesEdit extends FrameGeneral implements ActionListener{
	
	private JFrame seriesEditFrame = new JFrame();
	
	private JPanel topBarPanel = new JPanel();
	private JPanel userSectionPanel = new JPanel();
	
	private JButton saveButton = new JButton();
	private JButton backButton = new JButton();
	
	private JLabel titleLabel = new JLabel();
	private JLabel nameLabel = new JLabel();
	private JLabel authorLabel = new JLabel();
	private JLabel pubDateLabel = new JLabel();
	private JLabel startDateLabel = new JLabel();
	private JLabel lastDateLabel = new JLabel();
	private JLabel dateMadeLabel = new JLabel();
	private JLabel finishedReadLabel = new JLabel();
	
	private JTextField nameTField = new JTextField();
	private JTextField authorTField = new JTextField();
	private JTextField pubDateTField = new JTextField();
	private JTextField startDateTField = new JTextField();
	private JTextField lastDateTField = new JTextField();
	private JTextField dateMadeTField = new JTextField();
	private JTextField[] textFieldArr = new JTextField[6];
	
	private static ItemSeries seriesItemTemp;
	
	final String save = "save";
	final String back = "back";
	final String name = "name";
	final String author = "author";
	final String pubDate = "publishedDate";
	final String startDate = "startedDate";
	final String lastDate = "lastDate";
	final String dateMade = "dateMade";
	
	FrameSeriesEdit(ItemSeries seriesItem){		
		seriesItemTemp = seriesItem;
		
		topBarPanel.setBounds(0,0,500, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);
		
		textFieldBasics(nameTField, seriesItem.getName(), 250, 70, 150, 50, seriesEditFrame);
		textFieldBasics(authorTField, seriesItem.getAuthor(), 250, 140, 150, 50, seriesEditFrame);
		textFieldBasics(pubDateTField, seriesItem.getPubDate(), 250, 210, 150, 50, seriesEditFrame);
		textFieldBasics(startDateTField, seriesItem.getStartDate(), 250, 280, 150, 50, seriesEditFrame);
		textFieldBasics(lastDateTField, seriesItem.getLastDate(), 250, 350, 150, 50, seriesEditFrame);
		textFieldBasics(dateMadeTField, seriesItem.getDateMade(), 250, 420, 150, 50, seriesEditFrame);
		
		labelBasics(titleLabel, "Edit Series", 10, 0, 500, 50, contentLightBlue, titleFont, seriesEditFrame);
		labelBasics(nameLabel, "Name", 30, 70, 500, 50, Color.WHITE, normalFont, seriesEditFrame);
		labelBasics(authorLabel, "Author/s", 30, 140, 500, 50, Color.WHITE, normalFont, seriesEditFrame);
		labelBasics(pubDateLabel, "Publication Date", 30, 210, 500, 50, Color.WHITE, normalFont, seriesEditFrame);
		labelBasics(startDateLabel, "Started Reading On", 30, 280, 500, 50, Color.WHITE, normalFont, seriesEditFrame);
		labelBasics(lastDateLabel, "Last Time Read", 30, 350, 500, 50, Color.WHITE, normalFont, seriesEditFrame);
		labelBasics(dateMadeLabel, "Date Made", 30, 420, 500, 50, Color.WHITE, normalFont, seriesEditFrame);
		
		textFieldArr[0] = nameTField;
		textFieldArr[1] = authorTField;
		textFieldArr[2] = pubDateTField;
		textFieldArr[3] = startDateTField;
		textFieldArr[4] = lastDateTField;
		textFieldArr[5] = dateMadeTField;
		
		buttonBasics(saveButton, "Save", 195, 490, 100, 50, seriesEditFrame);
		buttonBasics(backButton, "Back", 320, 490, 100, 50, seriesEditFrame);
		
		saveButton.addActionListener(this);
		backButton.addActionListener(this);
		nameTField.addActionListener(this);
		pubDateTField.addActionListener(this);
		startDateTField.addActionListener(this);
		lastDateTField.addActionListener(this);
		dateMadeTField.addActionListener(this);
		
		saveButton.setActionCommand(save);
		backButton.setActionCommand(back);
		nameTField.setActionCommand(name);
		pubDateTField.setActionCommand(pubDate);
		startDateTField.setActionCommand(startDate);
		lastDateTField.setActionCommand(lastDate);
		dateMadeTField.setActionCommand(dateMade);
		
		userSectionPanel.setBounds(0,50,500, 700);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);
		
		seriesEditFrame.add(userSectionPanel);
		seriesEditFrame.add(topBarPanel);
		
		frameBasics(seriesEditFrame, 450, 600);
	}
	
	public void seriesEditFrameClose() {
		seriesEditFrame.removeAll();
	}

	@Override
	public void actionPerformed(ActionEvent e) {		
		if (e.getActionCommand().equals(save)) {
			System.out.println(save);
			seriesItemTemp.changeObjectInformation(textFieldArr[0].getText(), textFieldArr[1].getText(), 
													textFieldArr[2].getText(), textFieldArr[3].getText(),
													textFieldArr[4].getText(), textFieldArr[5].getText());
			seriesEditFrame.dispose();
			new FrameSeriesDisplay(seriesItemTemp);
		}
		else if(e.getActionCommand().equals(addNotes)) {
			System.out.println(addNotes);
		}
		else if(e.getActionCommand().equals(back)) {
			System.out.println(back);
			new FrameSeriesDisplay(seriesItemTemp);
			seriesEditFrame.dispose();
		}
	}
}
