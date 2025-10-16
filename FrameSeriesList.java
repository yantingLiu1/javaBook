import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class FrameSeriesList extends FrameGeneral implements ActionListener{

	private JFrame seriesListFrame = new JFrame();

	private JPanel topBarPanel = new JPanel();
	private JPanel userSectionPanel = new JPanel();
	private static JPanel  buttonsPanel = new JPanel();

	private static JScrollPane seriesListScrollPane = new JScrollPane();

	private JButton searchButton = new JButton();
	private JButton addSeriesButton = new JButton();
	private JButton backButton = new JButton();
	private JButton sortNameButton = new JButton();
	private JButton sortDateButton = new JButton();
	private JButton sortAuthorButton = new JButton();

	private JLabel titleLabel = new JLabel();
	private JLabel sortByLabel = new JLabel();

	private JTextField searchTextField = new JTextField();

	final String search = "search";
	final String searchText = "searchText";
	final String addSeries = "addseries";
	final String back = "back";
	final String sortName = "sortname";
	final String sortDate = "sortdate";
	final String sortAuthor = "sortauthor";

	final Dimension dimensionButton = new Dimension(10, 25);	

	FrameSeriesList(){		
		seriesListScrollPane.setBounds(10, 70, 300, 500);
		seriesListScrollPane.setBackground(Color.white);
		seriesListScrollPane.setForeground(Color.white);
		seriesListScrollPane.setOpaque(false);
		seriesListScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		seriesListScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		seriesListScrollPane.setVisible(true);
		seriesListScrollPane.setBorder(blueLine);

		topBarPanel.setBounds(0,0,500, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);

		labelBasics(titleLabel, "Series List", 10, 0, 500, 50, contentLightBlue, titleFont,seriesListFrame);
		labelBasics(sortByLabel, "Sort By: ", 400, 230, 100, 50, Color.white, normalFont,seriesListFrame);

		buttonBasics(searchButton, "Search", 400, 100, 100, 50,seriesListFrame);
		buttonBasics(backButton, "Back", 400, 520, 100, 50,seriesListFrame);
		buttonBasics(addSeriesButton, "Add Series", 375, 460, 150, 50, seriesListFrame);
		buttonBasics(sortNameButton, "Sort Name", 375, 280, 150, 50,seriesListFrame);
		sortNameButton.setHorizontalAlignment(SwingConstants.CENTER);
		buttonBasics(sortDateButton, "Sort Date", 375, 340, 150, 50,seriesListFrame);
		sortDateButton.setHorizontalAlignment(SwingConstants.CENTER);
		buttonBasics(sortAuthorButton, "Sort Author", 375, 400, 150, 50, seriesListFrame);
		
		searchButton.addActionListener(this);
		backButton.addActionListener(this);
		sortNameButton.addActionListener(this);
		sortDateButton.addActionListener(this);
		sortAuthorButton.addActionListener(this);
		addSeriesButton.addActionListener(this);
		searchTextField.addActionListener(this);
		searchButton.setActionCommand(search);
		backButton.setActionCommand(back);
		sortNameButton.setActionCommand(sortName);
		sortDateButton.setActionCommand(sortDate);
		sortAuthorButton.setActionCommand(sortAuthor);
		addSeriesButton.setActionCommand(addSeries);
		searchTextField.setActionCommand(searchText);
		
		textFieldBasics(searchTextField, "", 400, 160, 100, 50, seriesListFrame);
		sortByName();
		
		userSectionPanel.setBounds(0,50,600, 600);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);

		seriesListFrame.add(seriesListScrollPane);
		seriesListFrame.add(userSectionPanel);
		seriesListFrame.add(topBarPanel);

		frameBasics(seriesListFrame, 600, 650);

	}	

	private void sortByAuthor() {
		seriesListFrame.remove(buttonsPanel);
		buttonsPanel.removeAll();
		for(int i = 0; i < ItemSeries.getSeriesNameArrayAUTHOR().size(); i++) {
			JButton button = new JButton();
			button.setText(ItemSeries.getSeriesNameArrayAUTHOR().get(i));
			button.setMaximumSize(dimensionButton);
			button.setMinimumSize(dimensionButton);
			button.setBackground(Color.white);
			buttonsPanel.add(button);
			button.addActionListener(this);
			button.setActionCommand(ItemSeries.getSeriesNameArrayAUTHOR().get(i));
		}
		buttonsPanel.setLayout(new GridLayout(ItemSeries.getSeriesNameArrayAUTHOR().size(), 1));
		seriesListScrollPane.setViewportView(buttonsPanel);
	}

	private void sortByName() {
		seriesListFrame.remove(buttonsPanel);
		buttonsPanel.removeAll();
		for(int i = 0; i < ItemSeries.getSeriesNameArray().size(); i++) {
			JButton button = new JButton();
			button.setText(ItemSeries.getSeriesNameArrayALPHA().get(i));
			button.setMaximumSize(dimensionButton);
			button.setMinimumSize(dimensionButton);
			button.setBackground(Color.white);
			buttonsPanel.add(button);
			button.addActionListener(this);
			button.setActionCommand(ItemSeries.getSeriesNameArray().get(i));
		}
		buttonsPanel.setLayout(new GridLayout(ItemSeries.getSeriesNameArray().size(), 1));
		seriesListScrollPane.setViewportView(buttonsPanel);
	}
	
	private void sortByDate() {
		seriesListFrame.remove(buttonsPanel);
		buttonsPanel.removeAll();
		for(int i = 0; i < ItemSeries.getSeriesNameArrayDATE().size(); i++) {
			JButton button = new JButton();
			button.setText(ItemSeries.getSeriesNameArrayDATE().get(i));
			button.setMaximumSize(dimensionButton);
			button.setMinimumSize(dimensionButton);
			button.setBackground(Color.white);
			buttonsPanel.add(button);
			button.addActionListener(this);
			button.setActionCommand(ItemSeries.getSeriesNameArrayDATE().get(i));
		}
		buttonsPanel.setLayout(new GridLayout(ItemSeries.getSeriesNameArrayDATE().size(),1));
		seriesListScrollPane.setViewportView(buttonsPanel);
	}

	@Override
	public void actionPerformed(ActionEvent frameSeriesEvent) {

		if(frameSeriesEvent.getActionCommand().equals(back)) {
			System.out.println(back);
			new FrameMain();
			clearFrame();
		}
		else if(frameSeriesEvent.getActionCommand().equals(search)) {
			System.out.println(search);
			new FrameSearch(searchTextField.getText());
		}
		else if(frameSeriesEvent.getActionCommand().equals(sortDate)) {
			System.out.println(sortDate);
			this.sortByDate();
		}
		else if(frameSeriesEvent.getActionCommand().equals(sortAuthor)) {
			System.out.println(sortAuthor);
			this.sortByAuthor();
		}
		else if(frameSeriesEvent.getActionCommand().equals(sortName)){
			System.out.println(sortName);
			this.sortByName();
		}
		else if(frameSeriesEvent.getActionCommand().equals(addSeries)) {
			System.out.println(addSeries);
			new FrameSeriesAdd();
			clearFrame();
		}
		
		for(int i = 0; i < ItemSeries.getSeriesArray().size(); i++) {
			if(frameSeriesEvent.getActionCommand().equals(ItemSeries.getSeriesArray().get(i).getName())) {
				System.out.println(ItemSeries.getItemSeries(i));
				new FrameSeriesDisplay(ItemSeries.getSeriesArray().get(i));
				clearFrame();
			}
		}
	}

	private void clearFrame() {
		seriesListFrame.dispose();
	}
}
