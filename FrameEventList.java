import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class FrameEventList extends FrameGeneral implements ActionListener{
	private JFrame eventListFrame = new JFrame();

	private JPanel topBarPanel = new JPanel();
	private JPanel userSectionPanel = new JPanel();
	private JPanel buttonsPanel = new JPanel();

	private static JScrollPane eventListScrollPane = new JScrollPane();

	private JButton searchButton = new JButton();
	private JButton addEventButton = new JButton();
	private JButton backButton = new JButton();
	private JButton sortNameButton = new JButton();
	private JButton sortDateButton = new JButton();
	private JButton sortAuthorButton = new JButton();

	private JLabel titleLabel = new JLabel();
	private JLabel sortByLabel = new JLabel();

	private JTextField searchTextField = new JTextField();

	final String search = "search";
	final String addSeries = "addseries";
	final String back = "back";
	final String sortName = "sortname";
	final String sortDate = "sortdate";
	final String sortBook = "sortbook";

	final Dimension dimensionButton = new Dimension(10, 25);	
	
	FrameEventList(){		
		eventListScrollPane.setBounds(10, 70, 300, 500);
		eventListScrollPane.setBackground(Color.white);
		eventListScrollPane.setForeground(Color.white);
		eventListScrollPane.setOpaque(false);
		eventListScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		eventListScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		eventListScrollPane.setVisible(true);
		eventListScrollPane.setBorder(blueLine);

		topBarPanel.setBounds(0,0,500, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);

		labelBasics(titleLabel, "event List", 10, 0, 500, 50, contentLightBlue, titleFont,eventListFrame);
		labelBasics(sortByLabel, "Sort By: ", 400, 230, 100, 50, Color.white, normalFont,eventListFrame);
		
		searchButton.addActionListener(this);
		backButton.addActionListener(this);
		sortNameButton.addActionListener(this);
		sortDateButton.addActionListener(this);
		sortAuthorButton.addActionListener(this);
		addEventButton.addActionListener(this);
		searchTextField.addActionListener(this);
		sortNameButton.setActionCommand(sortName);
		sortDateButton.setActionCommand(sortDate);
		sortAuthorButton.setActionCommand(sortBook);
		searchButton.setActionCommand(search);
		backButton.setActionCommand(back);
		addEventButton.setActionCommand(addSeries);
		
		buttonBasics(searchButton, "Search", 400, 100, 100, 50,eventListFrame);
		buttonBasics(backButton, "Back", 400, 520, 100, 50,eventListFrame);
		buttonBasics(addEventButton, "Add Event", 375, 460, 150, 50, eventListFrame);
		buttonBasics(sortNameButton, "Sort Name", 375, 280, 150, 50,eventListFrame);
		sortNameButton.setHorizontalAlignment(SwingConstants.CENTER);
		buttonBasics(sortDateButton, "Sort Date", 375, 340, 150, 50,eventListFrame);
		sortDateButton.setHorizontalAlignment(SwingConstants.CENTER);
		buttonBasics(sortAuthorButton, "Sort Author", 375, 400, 150, 50, eventListFrame);
		
		textFieldBasics(searchTextField, "", 400, 160, 100, 50,eventListFrame);
		sortByName();

		buttonsPanel.setLayout(new GridLayout(ItemEvent.getEventNameArrayALPHA().size(), 1));

		userSectionPanel.setBounds(0,50,600, 600);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);

		eventListFrame.add(eventListScrollPane);
		eventListFrame.add(userSectionPanel);
		eventListFrame.add(topBarPanel);

		frameBasics(eventListFrame, 600, 650);

	}
	
	private void clearFrame() {
		eventListFrame.dispose();
	}
	
	private void sortByBook() {
		System.out.println("sortbyBook");
		eventListFrame.remove(buttonsPanel);
		buttonsPanel.removeAll();
		for(int i = 0; i < ItemEvent.getEventNameArrayBOOK().size(); i++) {
			JButton button = new JButton();
			button.setText(ItemEvent.getEventNameArrayBOOK().get(i));
			button.setMaximumSize(dimensionButton);
			button.setMinimumSize(dimensionButton);
			button.setBackground(Color.white);
			buttonsPanel.add(button);
			button.addActionListener(this);
			button.setActionCommand(ItemEvent.getEventNameArrayBOOK().get(i));
		}
		buttonsPanel.setLayout(new GridLayout(ItemEvent.getEventNameArrayBOOK().size(), 1));
		eventListScrollPane.setViewportView(buttonsPanel);
	}

	private void sortByName() {
		System.out.println("... sortbyName");
		eventListFrame.remove(buttonsPanel);
		buttonsPanel.removeAll();
		for(int i = 0; i < ItemEvent.getEventNameArrayALPHA().size(); i++) {
			System.out.println(ItemEvent.getEventNameArrayALPHA().get(i));
			JButton button = new JButton();
			button.setText(ItemEvent.getEventNameArrayALPHA().get(i));
			button.setMaximumSize(dimensionButton);
			button.setMinimumSize(dimensionButton);
			button.setBackground(Color.white);
			buttonsPanel.add(button);
			button.addActionListener(this);
			button.setActionCommand(ItemEvent.getEventNameArrayALPHA().get(i));
		}
		buttonsPanel.setLayout(new GridLayout(ItemEvent.getEventNameArrayALPHA().size(), 1));
		eventListScrollPane.setViewportView(buttonsPanel);		
	}
	
	private void sortByDate() {
		System.out.println("sortbyDate");
		eventListFrame.remove(buttonsPanel);
		buttonsPanel.removeAll();
		for(int i = 0; i < ItemEvent.getEventNameArrayDATE().size(); i++) {
			JButton button = new JButton();
			button.setText(ItemEvent.getEventNameArrayDATE().get(i));
			button.setMaximumSize(dimensionButton);
			button.setMinimumSize(dimensionButton);
			button.setBackground(Color.white);
			buttonsPanel.add(button);
			button.addActionListener(this);
			button.setActionCommand(ItemEvent.getEventNameArrayDATE().get(i));
		}
		buttonsPanel.setLayout(new GridLayout(ItemEvent.getEventNameArrayDATE().size(),1));
		eventListScrollPane.setViewportView(buttonsPanel);
	}
	
	@Override
	public void actionPerformed(ActionEvent frameEventEvent) {
		if(frameEventEvent.getActionCommand().equals(back)) {
			new FrameMain();
			clearFrame();
			System.out.println(back);
		}
		else if(frameEventEvent.getActionCommand().equals(search)) {
			System.out.println(search);
			new FrameSearch(searchTextField.getText());
		}
		else if(frameEventEvent.getActionCommand().equals(sortName)) {
			System.out.println(sortName);
			this.sortByName();

		}
		else if(frameEventEvent.getActionCommand().equals(sortBook)) {
			System.out.println(sortBook);
			this.sortByBook();
		}
		else if(frameEventEvent.getActionCommand().equals(sortDate)) {
			System.out.println(sortDate);
			this.sortByDate();
		}
		else if(frameEventEvent.getActionCommand().equals(addSeries)) {
			System.out.println(addSeries);
			new FrameEventAdd();
			clearFrame();
		}
		
		for(int i = 0; i < ItemEvent.getEventNameArrayALPHA().size(); i++) {
			if(frameEventEvent.getActionCommand().equals(ItemEvent.getEventNameArrayALPHA().get(i))) {
				System.out.println(ItemEvent.getEventNameArrayALPHA().get(i));
				new FrameEventDisplay(ItemEvent.getEventArray().get(i));
				eventListFrame.dispose();
			}
		}

	}
}
