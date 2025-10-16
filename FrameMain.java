import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.Border;

public class FrameMain extends FrameGeneral implements ActionListener{

	JFrame mainFrame = new JFrame();

	JPanel topBarPanel = new JPanel();
	JPanel userSectionPanel = new JPanel();

	JButton characterListButton = new JButton();
	JButton bookListButton = new JButton();
	JButton seriesListButton = new JButton();
	JButton eventListButton = new JButton();
	JButton searchButton = new JButton();
	JButton backButton = new JButton();

	JTextField searchTField = new JTextField();

	JLabel titleLabel = new JLabel();

	final String characterList = "characterlist";
	final String bookList = "booklist";
	final String seriesList = "seriesList";
	final String eventList = "eventList";
	final String search = "search";
	final String back = "back";

	FrameMain(){		
		topBarPanel.setBounds(0,0,500, 50);
		topBarPanel.setBackground(contentLightBlue);
		topBarPanel.setVisible(true);
		topBarPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		topBarPanel.setBorder(blueLine);

		labelBasics(titleLabel, "Bookkeeper", 10, 0, 500, 50, contentLightBlue, titleFont, mainFrame);

		buttonBasics(characterListButton, "Character List", 20, 270, 170, 50, mainFrame);
		buttonBasics(bookListButton, "Book List", 20, 170, 170, 50, mainFrame);
		buttonBasics(searchButton, "Search", 270, 70, 100, 50, mainFrame);
		buttonBasics(seriesListButton, "Series List", 20, 70, 170, 50, mainFrame);
		buttonBasics(eventListButton, "Event List", 20, 370, 170, 50, mainFrame);

		textFieldBasics(searchTField, "", 270, 130, 100, 50, mainFrame);

		userSectionPanel.setBounds(0,50,500, 490);
		userSectionPanel.setBackground(Color.white);
		userSectionPanel.setBorder(blueLine);
		userSectionPanel.setVisible(true);

		searchTField.addActionListener(this);
		characterListButton.addActionListener(this);
		bookListButton.addActionListener(this);
		seriesListButton.addActionListener(this);
		searchButton.addActionListener(this);
		eventListButton.addActionListener(this);
		characterListButton.setActionCommand(characterList);
		bookListButton.setActionCommand(bookList);
		seriesListButton.setActionCommand(seriesList);
		searchButton.setActionCommand(search);
		eventListButton.setActionCommand(eventList);

		mainFrame.add(userSectionPanel);
		mainFrame.add(topBarPanel);

		frameBasics(mainFrame, 450, 490);
	}

	private void close() {
		mainFrame.dispose();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getActionCommand().equals(characterList)) {
			System.out.println(characterList);
			new FrameCharacterList();
			close();
		}
		else if(e.getActionCommand().equals(bookList)) {
			System.out.println(bookList);
			new FrameBookList();
			close();
		}
		else if(e.getActionCommand().equals(seriesList)) {
			System.out.println(seriesList);
			new FrameSeriesList();
			close();
		}		
		else if(e.getActionCommand().equals(search)) {
			System.out.println(search);

			if(searchTField.getText().equals("")) {
				System.out.println("Nothing Searched");
			}
			else {
				System.out.println("searching");
				new FrameSearch(searchTField.getText());
			}

		}
		else if(e.getActionCommand().equals(eventList)) {
			System.out.println(eventList);
			new FrameEventList();
			close();
		}

	}
}
