import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class FrameSearch extends FrameGeneral implements ActionListener{
	JFrame searchFrame = new JFrame();
	JButton backButtonSearch = new JButton();
	final String backSearch = "backSearch";
	final Dimension dimensionButton = new Dimension(10, 25);

	public FrameSearch(String search) {
		JScrollPane pane = new JScrollPane();
		JPanel panel1 = new JPanel();
		JPanel panel2 = new JPanel();
		JPanel buttonsPanel = new JPanel();
		JLabel titleLabel = new JLabel();

		pane.setBounds(10, 70, 420, 300);
		pane.setBackground(Color.white);
		pane.setForeground(Color.white);
		pane.setOpaque(false);
		pane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		pane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		pane.setVisible(true);
		pane.setBorder(blueLine);

		int total = ItemEvent.getEventArray().size()+ItemSeries.getSeriesArray().size()+ItemCharacter.getCharacterArray().size()+ItemBook.getBookArray().size();

		boolean found = false;

		while(found == false) {

			for(int i = 0; i < ItemEvent.getEventArray().size(); i++) {
				for(int j = 0; j < ItemEvent.getEventArray().get(i).getInformation().length; j++) {
					if(search.equalsIgnoreCase(ItemEvent.getEventArray().get(i).getInformation()[j])) {	
						JButton button = new JButton();
						button.setText(search + " Event Found in: " + ItemEvent.getEventArray().get(i).getName());
						button.setMaximumSize(dimensionButton);
						button.setMinimumSize(dimensionButton);
						button.setBackground(Color.white);
						buttonsPanel.add(button);
						button.addActionListener(this);
						button.setActionCommand(ItemEvent.getEventArray().get(i).getName());
						found = true;
						break;
					}
				}

				if(found == true) {
					break;
				}
			}

			for(int i = 0; i < ItemCharacter.getCharacterArray().size(); i++) {
				for(int j = 0; j < ItemCharacter.getCharacterArray().get(i).getInformation().length; j++) {
					if(search.equalsIgnoreCase(ItemCharacter.getCharacterArray().get(i).getInformation()[j])) {
						JButton button = new JButton();
						button.setText(search + " Character Found in: " + ItemCharacter.getCharacterArray().get(i).getFirstName());
						button.setMaximumSize(dimensionButton);
						button.setMinimumSize(dimensionButton);
						button.setBackground(Color.white);
						buttonsPanel.add(button);
						button.addActionListener(this);
						button.setActionCommand(ItemCharacter.getCharacterArray().get(i).getFirstName());
						found = true;
						break;
					}
				}

				if(found == true) {
					break;
				}
			}

			for(int i = 0; i < ItemBook.getBookArray().size(); i++) {
				for(int j = 0; j < ItemBook.getBookArray().get(i).getInformation().length; j++) {
					if(search.equalsIgnoreCase(ItemBook.getBookArray().get(i).getInformation()[j])) {
						JButton button = new JButton();
						button.setText(search + " Book Found in: " + ItemBook.getBookArray().get(i).getName());
						button.setMaximumSize(dimensionButton);
						button.setMinimumSize(dimensionButton);
						button.setBackground(Color.white);
						buttonsPanel.add(button);
						button.addActionListener(this);
						button.setActionCommand(ItemBook.getBookArray().get(i).getName());
						found = true;
						break;
					}
				}

				if(found == true) {
					break;
				}
			}

			for(int i = 0; i < ItemSeries.getSeriesArray().size(); i++) {
				for(int j = 0; j < ItemSeries.getSeriesArray().get(i).getInformation().length; j++) {
					if(search.equalsIgnoreCase(ItemSeries.getSeriesArray().get(i).getInformation()[j])) {
						JButton button = new JButton();
						button.setText(search + " Series Found in: " + ItemSeries.getSeriesArray().get(i).getName());
						button.setMaximumSize(dimensionButton);
						button.setMinimumSize(dimensionButton);
						button.setBackground(Color.white);
						buttonsPanel.add(button);
						button.addActionListener(this);
						button.setActionCommand(ItemSeries.getSeriesArray().get(i).getName());
						found = true;
						break;
					}
				}

				if(found == true) {
					break;
				}
			}

			if(found == false)
				found = true;
		}

		buttonsPanel.setLayout(new GridLayout(total, 1));
		pane.setViewportView(buttonsPanel);


		labelBasics(titleLabel, "Search Results", 10,0, 500, 50, contentLightBlue, titleFont, searchFrame);
		buttonBasics(backButtonSearch, "Back", 175, 390, 100, 50, searchFrame);

		backButtonSearch.addActionListener(this);
		backButtonSearch.setActionCommand(backSearch);


		panel1.setBounds(0,0,500,50);
		panel1.setBackground(contentLightBlue);
		panel1.setVisible(true);
		panel1.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		panel1.setBorder(blueLine);

		panel2.setBounds(0, 50, 600, 600);
		panel2.setBackground(Color.white);
		panel2.setBorder(blueLine);
		panel2.setVisible(true);

		searchFrame.add(pane);
		searchFrame.add(panel1);
		searchFrame.add(panel2);

		frameBasics(searchFrame, 450, 500);


	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getActionCommand().equals(backSearch)) {
			System.out.println();
			searchFrame.dispose();
		}
		else {

			for(int i = 0; i < ItemCharacter.getCharacterArray().size(); i++) {
				if(e.getActionCommand().equals(ItemCharacter.getCharacterArray().get(i).getFirstName())) {
					new FrameCharacterDisplay(ItemCharacter.getCharacterArray().get(i));
					searchFrame.dispose(); 
					break;
				}
			}
			for(int i = 0; i < ItemEvent.getEventArray().size(); i++) {
				if(e.getActionCommand().equals(ItemEvent.getEventArray().get(i).getName())){
					new FrameEventDisplay(ItemEvent.getEventArray().get(i));
					searchFrame.dispose();
					break;
				}

			}
			for(int i = 0; i < ItemSeries.getSeriesArray().size(); i++){
				if(e.getActionCommand().equals(ItemSeries.getSeriesArray().get(i).getName())) {
					new FrameSeriesDisplay(ItemSeries.getSeriesArray().get(i));
					searchFrame.dispose();
					break;
				}

			}
			for(int i = 0; i < ItemBook.getBookArray().size(); i++) {
				if(e.getActionCommand().equals(ItemBook.getBookArray().get(i).getName())) {
					new FrameBookDisplay(ItemBook.getBookArray().get(i));
					searchFrame.dispose();
					break;
				}
			}

		}
	}	

}

