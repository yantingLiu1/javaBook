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

public class FrameSeriesAdd extends FrameGeneral implements ActionListener {
	private Scanner scan = new Scanner(System.in);

	private JFrame seriesAddFrame = new JFrame();
	private JFrame noteFrame = new JFrame();

	private JPanel topBarPanel = new JPanel();
	private JPanel userSectionPanel = new JPanel();

	private JButton addNotesButton = new JButton();
	private JButton saveButton = new JButton();
	private JButton backButton = new JButton();

	//radiobuttonissues
	private JRadioButton finishedReadButton = new JRadioButton();

	private JLabel titleLabel = new JLabel();
	private JLabel noteLabel = new JLabel();
	private JLabel nameLabel = new JLabel();
	private JLabel authorLabel = new JLabel();
	private JLabel pubDateLabel = new JLabel();
	private JLabel startDateLabel = new JLabel();
	private JLabel lastTimeReadLabel = new JLabel();
	private JLabel dateMadeLabel = new JLabel();
	private JLabel finishedReadLabel = new JLabel();

	private JTextField nameTField = new JTextField();
	private JTextField authorTField = new JTextField();
	private JTextField pubDateTField = new JTextField();
	private JTextField startDateTField = new JTextField();
	private JTextField lastTimeReadTField = new JTextField();
	private JTextField dateMadeTField = new JTextField();

	final String save = "save";
	final String addNotes = "addNotes";
	final String back = "back";
	final String name = "name";
	final String author = "author";
	final String pubDate = "pubDate";
	final String startDate = "startDate";
	final String lastTimeRead = "lastTimeRead";
	final String dateMade = "dateMade";

	FrameSeriesAdd(){		
		topBarPanel.setBounds(0,0,500, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);

		textFieldBasics(nameTField, "", 250, 70, 150, 50, seriesAddFrame);
		textFieldBasics(authorTField, "", 250, 140, 150, 50, seriesAddFrame);
		textFieldBasics(pubDateTField, "", 250, 210, 150, 50, seriesAddFrame);
		textFieldBasics(startDateTField, "", 250, 280, 150, 50, seriesAddFrame);
		textFieldBasics(lastTimeReadTField, "", 250, 350, 150, 50, seriesAddFrame);
		textFieldBasics(dateMadeTField, "", 250, 420, 150, 50, seriesAddFrame);

		labelBasics(titleLabel, "Add Series", 10, 0, 500, 50, contentLightBlue, titleFont, seriesAddFrame);
		labelBasics(nameLabel, "Name", 30, 70, 500, 50, Color.WHITE, normalFont, seriesAddFrame);
		labelBasics(authorLabel, "Author/s", 30, 140, 500, 50, Color.WHITE, normalFont, seriesAddFrame);
		labelBasics(pubDateLabel, "Publication Date", 30, 210, 500, 50, Color.WHITE, normalFont, seriesAddFrame);
		labelBasics(startDateLabel, "Started Reading On", 30, 280, 500, 50, Color.WHITE, normalFont, seriesAddFrame);
		labelBasics(lastTimeReadLabel, "Last Time Read", 30, 350, 500, 50, Color.WHITE, normalFont, seriesAddFrame);
		labelBasics(dateMadeLabel, "Date Made", 30, 420, 500, 50, Color.WHITE, normalFont, seriesAddFrame);
	
		buttonBasics(saveButton, "Save", 195, 490, 100, 50, seriesAddFrame);
		buttonBasics(backButton, "Back", 320, 490, 100, 50, seriesAddFrame);

		saveButton.addActionListener(this);
		addNotesButton.addActionListener(this);
		backButton.addActionListener(this);
		nameTField.addActionListener(this);
		authorTField.addActionListener(this);
		pubDateTField.addActionListener(this);
		startDateTField.addActionListener(this);
		lastTimeReadTField.addActionListener(this);
		dateMadeTField.addActionListener(this);
		saveButton.setActionCommand(save);
		addNotesButton.setActionCommand(addNotes);
		backButton.setActionCommand(back);
		nameTField.setActionCommand(name);
		authorTField.setActionCommand(author);
		pubDateTField.setActionCommand(pubDate);
		startDateTField.setActionCommand(startDate);
		lastTimeReadTField.setActionCommand(lastTimeRead);
		dateMadeTField.setActionCommand(dateMade);

		userSectionPanel.setBounds(0,50,500, 700);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);

		seriesAddFrame.add(userSectionPanel);
		seriesAddFrame.add(topBarPanel);

		frameBasics(seriesAddFrame, 450, 600);
	}

	@Override
	public void actionPerformed(ActionEvent e) {		
		if (e.getActionCommand().equals(save)) {
			System.out.println(save);
			seriesAddFrame.dispose();
			ItemSeries seriesTemp = new ItemSeries(nameTField.getText(), authorTField.getText(),
												   pubDateTField.getText(), startDateTField.getText(),
												   	lastTimeReadTField.getText(), dateMadeTField.getText(), true);
			new FrameSeriesList();

		}
		else if(e.getActionCommand().equals(addNotes)) {
			System.out.println(addNotes);
		}
		else if(e.getActionCommand().equals(back)) {
			System.out.println(back);
			new FrameSeriesList();
			seriesAddFrame.dispose();
		}
	}

}
