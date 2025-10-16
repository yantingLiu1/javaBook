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

public class FrameSeriesDisplay extends FrameGeneral implements ActionListener{
	private JFrame displaySeriesFrame = new JFrame();

	private JPanel topBarPanel = new JPanel();
	private JPanel userSectionPanel = new JPanel();

	private JLabel titleLabel = new JLabel();
	private JLabel nameLabel = new JLabel();
	private JLabel authorLabel = new JLabel();
	private JLabel pubDateLabel = new JLabel();
	private JLabel startReadDateLabel = new JLabel();
	private JLabel lastTimeReadLabel = new JLabel();
	private JLabel dateMadeLabel = new JLabel();
	
	private JButton editSeriesButton = new JButton();
	private JButton backButton = new JButton();
	private JButton deleteSeriesButton = new JButton();

	private JTextField nameTextField = new JTextField();
	private JTextField authorTextField = new JTextField();
	private JTextField pubDateTextField = new JTextField();
	private JTextField startReadDateTextField = new JTextField();
	private JTextField lastTimeReadTextField = new JTextField();
	private JTextField dateMadeTextField = new JTextField();
	private static ItemSeries seriesItemTemp;

	final String editSeries = "editseries";
	final String back = "back";
	final String deleteSeries = "deleteseries";
	
	FrameSeriesDisplay(ItemSeries itemSeries){
		seriesItemTemp = itemSeries;
		topBarPanel.setBounds(0,0,750, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);	 
		
		labelBasics(titleLabel, seriesItemTemp.getName(), 10, 0, 1000, 50, contentLightBlue, titleFont, displaySeriesFrame);
		labelBasics(nameLabel, "Name:", 30, 70, 150, 50, Color.white, normalFont, displaySeriesFrame);
		labelBasics(authorLabel, "Books:", 30, 120, 150, 50, Color.white, normalFont, displaySeriesFrame);
		labelBasics(pubDateLabel, "Publication Date:", 30, 170, 190, 50, Color.white, normalFont, displaySeriesFrame);
		labelBasics(startReadDateLabel, "Timing:", 30, 220, 150, 50, Color.white, normalFont, displaySeriesFrame);
		labelBasics(lastTimeReadLabel, "Last Time Read", 30, 270, 170, 50, Color.white, normalFont, displaySeriesFrame);
		labelBasics(dateMadeLabel, "Date Made:", 30, 320, 150, 50, Color.white, normalFont, displaySeriesFrame);
		
		textFieldBasics(nameTextField, seriesItemTemp.getName(), 240, 80, 150, 30, displaySeriesFrame);
		textFieldBasics(authorTextField, itemSeries.getAuthor(),240, 130, 150, 30, displaySeriesFrame);
		textFieldBasics(pubDateTextField, itemSeries.getPubDate(),240, 180, 150, 30, displaySeriesFrame);
		textFieldBasics(startReadDateTextField, itemSeries.getStartDate(),240, 230, 150, 30, displaySeriesFrame);
		textFieldBasics(lastTimeReadTextField, itemSeries.getLastDate(),240, 280, 150, 30, displaySeriesFrame);
		textFieldBasics(dateMadeTextField, itemSeries.getDateMade(), 240, 330, 150, 30, displaySeriesFrame);
		
		buttonBasics(editSeriesButton, "Edit Series", 200, 380, 145, 50, displaySeriesFrame);
		buttonBasics(backButton, "Back", 350, 380, 100, 50, displaySeriesFrame);
		buttonBasics(deleteSeriesButton, "Delete Series", 25, 380, 165, 50, displaySeriesFrame);
		
		editSeriesButton.addActionListener(this);
		backButton.addActionListener(this);
		deleteSeriesButton.addActionListener(this);
		editSeriesButton.setActionCommand(editSeries);
		backButton.setActionCommand(back);
		deleteSeriesButton.setActionCommand(deleteSeries);
		
		displaySeriesFrame.add(userSectionPanel);
		displaySeriesFrame.add(topBarPanel);
		
		userSectionPanel.setBounds(0,50,750, 700);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);
		
		frameBasics(displaySeriesFrame, 500, 480);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getActionCommand().equals(editSeries)) {
			System.out.println(editSeries);
			new FrameSeriesEdit(seriesItemTemp);
			displaySeriesFrame.dispose();
		}
		else if(e.getActionCommand().equals(back)) {
			System.out.println(back);
			new FrameSeriesList();
			displaySeriesFrame.dispose();
		}
		else if(e.getActionCommand().equals(deleteSeries)) {
			System.out.println(deleteSeries);
			seriesItemTemp.deleteFile();
			displaySeriesFrame.dispose();
			new FrameSeriesList();
		}
		
	}
}
