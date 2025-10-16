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

public class FrameCharacterList extends FrameGeneral implements ActionListener {
	JFrame characterListFrame = new JFrame();

	JPanel topBarPanel = new JPanel();
	JPanel userSectionPanel = new JPanel();
	JPanel sortByPanel = new JPanel();
	JPanel buttonsPanel = new JPanel();

	JScrollPane characterListScrollPane = new JScrollPane();

	JButton searchButton = new JButton();
	JButton addCharacterButton = new JButton();
	JButton backButton = new JButton();
	JButton sortNameButton = new JButton();
	JButton sortDateButton = new JButton();
	JButton sortAuthorButton = new JButton();

	ArrayList<JButton> characterList = new ArrayList<JButton>();

	JLabel titleLabel = new JLabel();
	JLabel sortByLabel = new JLabel();

	JTextField searchTextField = new JTextField();

	final String search = "search";
	final String addCharacter = "addseries";
	final String back = "back";
	final String sortName = "sortname";
	final String sortDate = "sortdate";
	final String sortAuthor = "sortauthor";

	final Dimension dimensionButton = new Dimension(10, 25);	
	
	FrameCharacterList(){		
		characterListScrollPane.setBounds(10, 70, 300, 500);
		characterListScrollPane.setBackground(Color.white);
		characterListScrollPane.setForeground(Color.white);
		characterListScrollPane.setOpaque(false);
		characterListScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		characterListScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		characterListScrollPane.setVisible(true);
		characterListScrollPane.setBorder(blueLine);

		topBarPanel.setBounds(0,0,500, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);

		labelBasics(titleLabel, "Character List", 10, 0, 500, 50, contentLightBlue, titleFont,characterListFrame);
		labelBasics(sortByLabel, "Sort By: ", 400, 230, 100, 50, Color.white, normalFont,characterListFrame);
		
		searchButton.addActionListener(this);
		backButton.addActionListener(this);
		sortNameButton.addActionListener(this);
		sortDateButton.addActionListener(this);
		sortAuthorButton.addActionListener(this);
		searchTextField.addActionListener(this);
		searchButton.setActionCommand(search);
		backButton.setActionCommand(back);
		sortNameButton.setActionCommand(sortName);
		sortDateButton.setActionCommand(sortDate);
		sortAuthorButton.setActionCommand(sortAuthor);
		addCharacterButton.addActionListener(this);
		addCharacterButton.setActionCommand(addCharacter);

		buttonBasics(searchButton, "Search", 400, 100, 100, 50,characterListFrame);
		buttonBasics(backButton, "Back", 400, 520, 100, 50,characterListFrame);
		buttonBasics(addCharacterButton, "Add Character", 364, 460, 175, 50, characterListFrame);
		buttonBasics(sortNameButton, "Sort Name", 375, 280, 150, 50,characterListFrame);
		sortNameButton.setHorizontalAlignment(SwingConstants.CENTER);
		buttonBasics(sortDateButton, "Sort Date", 375, 340, 150, 50,characterListFrame);
		sortDateButton.setHorizontalAlignment(SwingConstants.CENTER);
		buttonBasics(sortAuthorButton, "Sort Book", 375, 400, 150, 50, characterListFrame);
		
		textFieldBasics(searchTextField, "", 400, 160, 100, 50,characterListFrame);

		sortByName();

		buttonsPanel.setLayout(new GridLayout(ItemCharacter.getCharacterNameArray().size(), 1));

		userSectionPanel.setBounds(0,50,600, 600);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);

		characterListFrame.add(characterListScrollPane);
		characterListFrame.add(userSectionPanel);
		characterListFrame.add(topBarPanel);

		frameBasics(characterListFrame, 600, 650);

	}
	

	private void sortByAuthor() {
		characterListFrame.remove(buttonsPanel);
		buttonsPanel.removeAll();
		for(int i = 0; i < ItemCharacter.getCharacterNameArrayBOOK().size(); i++) {
			JButton button = new JButton();
			button.setText(ItemCharacter.getCharacterNameArrayBOOK().get(i));
			button.setMaximumSize(dimensionButton);
			button.setMinimumSize(dimensionButton);
			button.setBackground(Color.white);
			buttonsPanel.add(button);
			button.addActionListener(this);
			button.setActionCommand(ItemCharacter.getCharacterNameArrayBOOK().get(i));
		}
		buttonsPanel.setLayout(new GridLayout(ItemCharacter.getCharacterNameArrayBOOK().size(), 1));
		characterListScrollPane.setViewportView(buttonsPanel);
	}

	private void sortByName() {
		characterListFrame.remove(buttonsPanel);
		buttonsPanel.removeAll();
		for(int i = 0; i < ItemCharacter.getCharacterNameArray().size(); i++) {
			JButton button = new JButton();
			button.setText(ItemCharacter.getCharacterNameArrayALPHA().get(i));
			button.setMaximumSize(dimensionButton);
			button.setMinimumSize(dimensionButton);
			button.setBackground(Color.white);
			buttonsPanel.add(button);
			button.addActionListener(this);
			button.setActionCommand(ItemCharacter.getCharacterNameArrayALPHA().get(i));
		}
		buttonsPanel.setLayout(new GridLayout(ItemCharacter.getCharacterNameArray().size(), 1));
		characterListScrollPane.setViewportView(buttonsPanel);
	}
	
	private void sortByDate() {
		characterListFrame.remove(buttonsPanel);
		buttonsPanel.removeAll();
		for(int i = 0; i < ItemCharacter.getCharacterNameArrayDATE().size(); i++) {
			JButton button = new JButton();
			button.setText(ItemCharacter.getCharacterNameArrayDATE().get(i));
			button.setMaximumSize(dimensionButton);
			button.setMinimumSize(dimensionButton);
			button.setBackground(Color.white);
			buttonsPanel.add(button);
			button.addActionListener(this);
			button.setActionCommand(ItemCharacter.getCharacterNameArrayDATE().get(i));
		}
		buttonsPanel.setLayout(new GridLayout(ItemCharacter.getCharacterNameArrayDATE().size(),1));
		characterListScrollPane.setViewportView(buttonsPanel);
	}

	private void close() {
		characterListFrame.dispose();
	}
	
	@Override
	public void actionPerformed(ActionEvent frameCharacterEvent) {
		
		if(frameCharacterEvent.getActionCommand().equals(back)) {
			new FrameMain();
			close();
			System.out.println(back);
		}
		else if(frameCharacterEvent.getActionCommand().equals(search)) {
			System.out.println(search);
			new FrameSearch(searchTextField.getText());
		}
		else if(frameCharacterEvent.getActionCommand().equals(sortName)) {
			System.out.println(sortName);
			this.sortByName();
		}
		else if(frameCharacterEvent.getActionCommand().equals(sortAuthor)) {
			System.out.println(sortAuthor);
			this.sortByAuthor();
		}
		else if(frameCharacterEvent.getActionCommand().equals(sortDate)) {
			System.out.println(sortDate);
			this.sortByDate();
		}
		else if(frameCharacterEvent.getActionCommand().equals(addCharacter)) {
			System.out.println(addCharacter);
			new FrameCharacterAdd();
			close();
		}
		
		for(int i = 0; i < ItemCharacter.getCharacterNameArrayALPHA().size(); i++) {
			if(frameCharacterEvent.getActionCommand().equals(ItemCharacter.getCharacterNameArrayALPHA().get(i))) {
				System.out.println(ItemCharacter.getCharacterNameArrayALPHA().get(i));
				new FrameCharacterDisplay(ItemCharacter.getCharacterArray().get(i));
				close();
			}
		}	

	}
}
