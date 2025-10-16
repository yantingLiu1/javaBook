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

public class FrameBookList extends FrameGeneral implements ActionListener{
	JFrame bookListFrame = new JFrame();

	JPanel topBarPanel = new JPanel();
	JPanel userSectionPanel = new JPanel();
	JPanel sortByPanel = new JPanel();
	JPanel buttonsPanel = new JPanel();

	JScrollPane bookListScrollPane = new JScrollPane(buttonsPanel);

	JButton searchButton = new JButton();
	JButton addBookButton = new JButton();
	JButton backButton = new JButton();
	JButton sortNameButton = new JButton();
	JButton sortDateButton = new JButton();
	JButton sortAuthorButton = new JButton();

	ArrayList<JButton> seriesList = new ArrayList<JButton>();

	JLabel titleLabel = new JLabel();
	JLabel sortByLabel = new JLabel();

	JTextField searchTextField = new JTextField();

	final String search = "search";
	final String addBook = "addseries";
	final String back = "back";
	final String sortName = "sortname";
	final String sortDate = "sortdate";
	final String sortAuthor = "sortauthor";

	final Dimension dimensionButton = new Dimension(10, 25);	

	FrameBookList(){		
		bookListScrollPane.setBounds(10, 70, 300, 500);
		bookListScrollPane.setBackground(Color.white);
		bookListScrollPane.setForeground(Color.white);
		bookListScrollPane.setOpaque(false);
		bookListScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		bookListScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		bookListScrollPane.setVisible(true);
		bookListScrollPane.setBorder(blueLine);

		topBarPanel.setBounds(0,0,500, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);

		labelBasics(titleLabel, "Book List", 10, 0, 500, 50, contentLightBlue, titleFont,bookListFrame);
		labelBasics(sortByLabel, "Sort By: ", 400, 230, 100, 50, Color.white, normalFont,bookListFrame);

		searchButton.addActionListener(this);
		backButton.addActionListener(this);
		sortNameButton.addActionListener(this);
		sortDateButton.addActionListener(this);
		sortAuthorButton.addActionListener(this);
		addBookButton.addActionListener(this);
		searchTextField.addActionListener(this);
		searchButton.setActionCommand(search);
		backButton.setActionCommand(back);
		sortNameButton.setActionCommand(sortName);
		sortDateButton.setActionCommand(sortDate);
		sortAuthorButton.setActionCommand(sortAuthor);
		addBookButton.setActionCommand(addBook);

		buttonBasics(searchButton, "Search", 400, 100, 100, 50,bookListFrame);
		buttonBasics(backButton, "Back", 400, 520, 100, 50,bookListFrame);
		buttonBasics(addBookButton, "Add Book", 375, 460, 150, 50, bookListFrame);
		buttonBasics(sortNameButton, "Sort Name", 375, 280, 150, 50,bookListFrame);
		sortNameButton.setHorizontalAlignment(SwingConstants.CENTER);
		buttonBasics(sortDateButton, "Sort Date", 375, 340, 150, 50,bookListFrame);
		sortDateButton.setHorizontalAlignment(SwingConstants.CENTER);
		buttonBasics(sortAuthorButton, "Sort Author", 375, 400, 150, 50, bookListFrame);

		textFieldBasics(searchTextField, "", 400, 160, 100, 50,bookListFrame);

		this.sortByName();

		buttonsPanel.setLayout(new GridLayout(ItemBook.getBookNameArray().size(), 1));

		userSectionPanel.setBounds(0,50,600, 600);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);

		bookListFrame.add(bookListScrollPane);
		bookListFrame.add(userSectionPanel);
		bookListFrame.add(topBarPanel);

		frameBasics(bookListFrame, 600, 650);

	}

	private void sortByName() {
		bookListFrame.remove(buttonsPanel);
		buttonsPanel.removeAll();
		for(int i = 0; i < ItemBook.getBookNameArray().size(); i++) {
			JButton button = new JButton();
			button.setText(ItemBook.getBookNameArrayALPHA().get(i));
			button.setMaximumSize(dimensionButton);
			button.setMinimumSize(dimensionButton);
			button.setBackground(Color.white);
			buttonsPanel.add(button);
			button.addActionListener(this);
			button.setActionCommand(ItemBook.getBookNameArray().get(i));
		}
		buttonsPanel.setLayout(new GridLayout(ItemBook.getBookNameArray().size(), 1));
		bookListScrollPane.setViewportView(buttonsPanel);
	}

	private void sortByDate() {
		bookListFrame.remove(buttonsPanel);
		buttonsPanel.removeAll();
		for(int i = 0; i < ItemBook.getBookNameArrayDATE().size(); i++) {
			JButton button = new JButton();
			button.setText(ItemBook.getBookNameArrayDATE().get(i));
			button.setMaximumSize(dimensionButton);
			button.setMinimumSize(dimensionButton);
			button.setBackground(Color.white);
			buttonsPanel.add(button);
			button.addActionListener(this);
			button.setActionCommand(ItemBook.getBookNameArrayDATE().get(i));
		}
		buttonsPanel.setLayout(new GridLayout(ItemBook.getBookNameArrayDATE().size(),1));
		bookListScrollPane.setViewportView(buttonsPanel);
	}

	private void sortByAuthor() {
		bookListFrame.remove(buttonsPanel);
		buttonsPanel.removeAll();
		for(int i = 0; i < ItemBook.getBookNameArrayAUTHOR().size(); i++) {
			JButton button = new JButton();
			button.setText(ItemBook.getBookNameArrayAUTHOR().get(i));
			button.setMaximumSize(dimensionButton);
			button.setMinimumSize(dimensionButton);
			button.setBackground(Color.white);
			buttonsPanel.add(button);
			button.addActionListener(this);
			button.setActionCommand(ItemBook.getBookNameArrayAUTHOR().get(i));
		}
		buttonsPanel.setLayout(new GridLayout(ItemBook.getBookNameArrayAUTHOR().size(), 1));
		bookListScrollPane.setViewportView(buttonsPanel);
	}

	@Override
	public void actionPerformed(ActionEvent frameBookEvent) {
		if(frameBookEvent.getActionCommand().equals(back)) {
			new FrameMain();
			bookListFrame.dispose();
			System.out.println(back);
		}
		else if(frameBookEvent.getActionCommand().equals(search)) {
			System.out.println(search);
			new FrameSearch(searchTextField.getText());
		}
		else if(frameBookEvent.getActionCommand().equals(sortName)) {
			System.out.println(sortName);
			sortByName();
		}
		else if(frameBookEvent.getActionCommand().equals(sortAuthor)) {
			System.out.println(sortAuthor);
			sortByAuthor();
		}
		else if(frameBookEvent.getActionCommand().equals(sortDate)) {
			System.out.println(sortDate);
			sortByDate();
		}
		else if(frameBookEvent.getActionCommand().equals(addBook)) {
			System.out.println(addBook);
			new FrameBookAdd();
			bookListFrame.dispose();
		}
		for(int i = 0; i < ItemBook.getBookNameArray().size(); i++) {
			if(frameBookEvent.getActionCommand().equals(ItemBook.getItemBook(i).getName())) {
				System.out.println(ItemBook.getItemBook(i).getName());
				new FrameBookDisplay(ItemBook.getItemBook(i));
				bookListFrame.dispose();
			}
		}
	}
}
