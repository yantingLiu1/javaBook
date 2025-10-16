import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FrameBookAdd extends FrameGeneral implements ActionListener{
	private JFrame bookAddFrame = new JFrame();
	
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
	final String startDate = "startDate";
	final String dateAdded = "dateAdded";
	final String lastTimeRead = "lastTimeRead";
	
	FrameBookAdd(){		
		topBarPanel.setBounds(0,0,500, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);
		
		textFieldBasics(nameTField, "", 250, 70, 150, 50, bookAddFrame);
		textFieldBasics(authorTField, "", 250, 140, 150, 50, bookAddFrame);
		textFieldBasics(seriesTField, "", 250, 210, 150, 50, bookAddFrame);
		textFieldBasics(pubDateTField, "", 250, 280, 150, 50, bookAddFrame);
		textFieldBasics(dateAddedTField, "", 250, 350, 150, 50, bookAddFrame);
		textFieldBasics(lastTimeReadTField, "", 250, 420, 150, 50, bookAddFrame);
		
		labelBasics(titleLabel, "Add Book", 10, 0, 500, 50, contentLightBlue, titleFont, bookAddFrame);
		labelBasics(titleBookLabel, "Title", 30, 70, 500, 50, Color.WHITE, normalFont, bookAddFrame);
		labelBasics(authorLabel, "Author/s", 30, 140, 500, 50, Color.WHITE, normalFont, bookAddFrame);
		labelBasics(seriesLabel, "Series", 30, 210, 500, 50, Color.WHITE, normalFont, bookAddFrame);
		labelBasics(pubDateLabel, "Publication Date", 30, 280, 500, 50, Color.WHITE, normalFont, bookAddFrame);
		labelBasics(dateAddedLabel, "Date Added", 30, 350, 500, 50, Color.WHITE, normalFont, bookAddFrame);
		labelBasics(lastTimeReadLabel, "Last Time Read", 30, 420, 500, 50, Color.WHITE, normalFont, bookAddFrame);
		
		buttonBasics(saveButton, "Save", 195, 490, 100, 50, bookAddFrame);
		buttonBasics(backButton, "Back", 320, 490, 85, 50, bookAddFrame);
		
		saveButton.addActionListener(this);
		backButton.addActionListener(this);
		nameTField.addActionListener(this);
		authorTField.addActionListener(this);
		seriesTField.addActionListener(this);
		pubDateTField.addActionListener(this);
		dateAddedTField.addActionListener(this);
		lastTimeReadTField.addActionListener(this);
		saveButton.setActionCommand(save);
		backButton.setActionCommand(back);
		nameTField.setActionCommand(name);
		authorTField.setActionCommand(author);
		seriesTField.setActionCommand(series);
		pubDateTField.setActionCommand(startDate);
		dateAddedTField.setActionCommand(dateAdded);
		lastTimeReadTField.setActionCommand(lastTimeRead);
		
		userSectionPanel.setBounds(0,50,500, 700);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);
		
		bookAddFrame.add(userSectionPanel);
		bookAddFrame.add(topBarPanel);
		
		frameBasics(bookAddFrame, 450, 600);
	}

	@Override
	public void actionPerformed(ActionEvent e) {		
		if (e.getActionCommand().equals(save)) {
			System.out.println(save);
			ItemBook bookTemp = new ItemBook(nameTField.getText(), authorTField.getText(), seriesTField.getText(),
											pubDateTField.getText(), dateAddedTField.getText(), lastTimeReadTField.getText());			
			new FrameBookList();
			bookTemp.getAuthor();
			bookAddFrame.dispose();
		}
		else if(e.getActionCommand().equals(addNotes)) {
			System.out.println(addNotes);
		}
		else if(e.getActionCommand().equals(back)) {
			System.out.println(back);
			bookAddFrame.dispose();
			new FrameBookList();
		}
	}	
}
