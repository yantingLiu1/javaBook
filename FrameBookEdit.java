import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FrameBookEdit extends FrameGeneral implements ActionListener{
	private JFrame bookEditFrame = new JFrame();
	
	private JPanel topBarPanel = new JPanel();
	private JPanel userSectionPanel = new JPanel();
	
	private JButton saveButton = new JButton();
	private JButton backButton = new JButton();
	
	private JLabel titleLabel = new JLabel();
	private JLabel titleBookLabel = new JLabel();
	private JLabel authorLabel = new JLabel();
	private JLabel seriesLabel = new JLabel();
	private JLabel pubDateLabel = new JLabel();
	private JLabel dateAddedLabel = new JLabel();
	private JLabel lastTimeReadLabel = new JLabel();
	
	private JTextField nameTField = new JTextField();
	private JTextField authorTField = new JTextField();
	private JTextField seriesTField = new JTextField();
	private JTextField pubDateTField = new JTextField();
	private JTextField dateAddedTField = new JTextField();
	private JTextField lastTimeReadTField = new JTextField();
	
	final String save = "save";
	final String back = "back";
	
	final String name = "name";
	final String author = "author";
	final String series = "series";
	final String pubDate = "pubDate";
	final String dateAdded = "dateAdded";
	final String lastTimeRead = "lastTimeRead";
	
	private static ItemBook bookTemp;
	
	FrameBookEdit(ItemBook book){	
		bookTemp = book;
		topBarPanel.setBounds(0,0,500, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);
		
		textFieldBasics(nameTField, bookTemp.getName(), 250, 70, 150, 50,bookEditFrame);
		textFieldBasics(authorTField, bookTemp.getAuthor(), 250, 140, 150, 50,bookEditFrame);
		textFieldBasics(seriesTField, bookTemp.getSeries(), 250, 210, 150, 50,bookEditFrame);
		textFieldBasics(pubDateTField, bookTemp.getPubDate(), 250, 280, 150, 50,bookEditFrame);
		textFieldBasics(dateAddedTField, bookTemp.getDateMade(), 250, 350, 150, 50,bookEditFrame);
		textFieldBasics(lastTimeReadTField, bookTemp.getLastDate(), 250, 420, 150, 50,bookEditFrame);
		
		labelBasics(titleLabel, "Edit Book", 10, 0, 500, 50, contentLightBlue, titleFont,bookEditFrame);
		labelBasics(titleBookLabel, "Title", 30, 70, 500, 50, Color.WHITE, normalFont,bookEditFrame);
		labelBasics(authorLabel, "Author/s", 30, 140, 500, 50, Color.WHITE, normalFont,bookEditFrame);
		labelBasics(seriesLabel, "Series", 30, 210, 500, 50, Color.WHITE, normalFont,bookEditFrame);
		labelBasics(pubDateLabel, "Publication Date", 30, 280, 500, 50, Color.WHITE, normalFont,bookEditFrame);
		labelBasics(dateAddedLabel, "Date Added", 30, 350, 500, 50, Color.WHITE, normalFont,bookEditFrame);
		labelBasics(lastTimeReadLabel, "Last Time Read", 30, 420, 500, 50, Color.white, normalFont, bookEditFrame);
		
		buttonBasics(saveButton, "Save", 195, 490, 100, 50,bookEditFrame);
		buttonBasics(backButton, "Back", 320, 490, 85, 50,bookEditFrame);
		
		saveButton.addActionListener(this);
		backButton.addActionListener(this);
		nameTField.addActionListener(this);
		authorTField.addActionListener(this);
		pubDateTField.addActionListener(this);
		seriesTField.addActionListener(this);
		dateAddedTField.addActionListener(this);
		lastTimeReadTField.addActionListener(this);
		saveButton.setActionCommand(save);
		backButton.setActionCommand(back);
		nameTField.setActionCommand(name);
		authorTField.setActionCommand(author);
		pubDateTField.setActionCommand(pubDate);
		seriesTField.setActionCommand(series);
		dateAddedTField.setActionCommand(dateAdded);
		lastTimeReadTField.setActionCommand(lastTimeRead);
		
		userSectionPanel.setBounds(0,50,500, 700);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);
		
		bookEditFrame.add(userSectionPanel);
		bookEditFrame.add(topBarPanel);
		
		bookEditFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		bookEditFrame.setSize(450,600);
		bookEditFrame.getContentPane().setBackground(Color.WHITE);
		bookEditFrame.setVisible(true);
		bookEditFrame.setResizable(false);
		bookEditFrame.setLayout(null);
		bookEditFrame.setTitle("Bookkeeper");
	}
	
	public void bookEditFrameClose() {
		bookEditFrame.dispose();
	}

	@Override
	public void actionPerformed(ActionEvent e) {		
		if (e.getActionCommand().equals(save)) {
			System.out.println(save);
			bookTemp.changeObjectInformation(nameTField.getText(), authorTField.getText(), pubDateTField.getText(),
											seriesTField.getText(), dateAddedTField.getText(), lastTimeReadTField.getText(), true);		
			new FrameBookDisplay(bookTemp);
			bookEditFrame.dispose();
		}
		else if(e.getActionCommand().equals(addNotes)) {
			System.out.println(addNotes);
		}
		else if(e.getActionCommand().equals(back)) {
			System.out.println(back);
			new FrameBookDisplay(bookTemp);
			bookEditFrame.dispose();
		}
	}
	
}
