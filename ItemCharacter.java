import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;
//NOTES and IMAGE
public class ItemCharacter{

	private String firstName;
	private String lastName;
	private String book;
	private String series;
	private String dateMade;

	private File character;

	private boolean deleted;
	private static ArrayList<String> characterName = new ArrayList<String>();
	private static ArrayList<ItemCharacter> characterArray = new ArrayList<ItemCharacter>();


	private int[] monthsByNumber = new int[12];
	private String[] monthsByName = {"january", "february", "march", "april", "may", "june", "july", "august", "september"
			, "october", "november", "december"};
	private String[] characterInformation = new String[5];

	ItemCharacter(String firstNameTemp, String lastNameTemp, String bookTemp, String seriesTemp, String dateMadeTemp){
		this.firstName = firstNameTemp;
		this.lastName = lastNameTemp;
		this.book = bookTemp;
		this.series = seriesTemp;
		this.dateMade = dateMadeTemp;
		character = new File("character, " + firstName + lastName + book + ".txt");
		characterName.add(firstName+lastName);
		characterArray.add(this);

		this.setInformation();
		this.changeFile();
	}
	
	public static ArrayList<ItemCharacter> getCharacterArray(){
		return characterArray;
	}
	
	public static ItemCharacter getItemCharacter(int index) {
		for(int i = 0; i < characterName.size(); i++) {
			if(characterName.get(i).equals(characterArray.get(i).getFirstName() + characterArray.get(i).getLastName())) {
				return characterArray.get(i);
			}
		}
		return characterArray.get(0);
	}

	public void changeObjectInformation(String firstNameTemp, String lastNameTemp, String pubDateTemp, String series, String lastDateTemp) {
		this.setFirstName(firstNameTemp);
		this.setLastName(lastNameTemp);
		this.setBook(pubDateTemp);
		this.setSeries(series);
		this.setDateMade(lastDateTemp);
		this.deleteFile();
		
		character = new File("character, " + firstName + lastName + book + ".txt");
		this.setInformation();
		this.changeFile();
		characterName.add(firstName+lastName);
		characterArray.add(this);
	}
	
	public static ArrayList<String> getCharacterNameArray(){
		return characterName;
	}

	public static void clearSeriesNameArray() {
		characterName.clear();
	}

	public static ArrayList<String> getCharacterNameArrayALPHA(){
		for(int i = 0; i < characterName.size()-1; i++) {
			int minimum = i;
			String minimumString = characterName.get(i);
			for(int j = i + 1; j < characterName.size(); j++) {
				if(characterName.get(j).compareTo(minimumString) < 0) {
					minimum = j;
					minimumString = characterName.get(j);
				}
			}
			if(minimum != i) {
				String temp = characterName.get(minimum);
				characterName.set(minimum, characterName.get(i));
				characterName.set(i, temp);
			}
		}
		return characterName;
	}

	public static boolean searchName(String x) {
		for(int i = 0; i < getCharacterNameArrayALPHA().size(); i++) {
			if(x.equals(getCharacterNameArrayALPHA().get(i))) {
				return true;
			}
		}
		
		return false;
	}
	
	
	public static ArrayList<String> getCharacterNameArrayBOOK(){

		ArrayList<String> bookArr  = new ArrayList<String>();

		for(int i = 0; i < characterArray.size()-1; i++) {
			int minimum = i;
			String minimumString = characterArray.get(i).getBookName();
			for(int j = i + 1; j < characterArray.size(); j++) {
				if(characterArray.get(j).getBookName().compareTo(minimumString) < 0) {
					minimum = j;
					minimumString = characterArray.get(j).getBookName();
				}
			}
			if(minimum != i) {
				ItemCharacter temp = characterArray.get(minimum);
				characterArray.set(minimum, characterArray.get(i));
				characterArray.set(i, temp);
			}
		}

		for(int i = 0; i < characterArray.size(); i++) {
			bookArr.add(characterArray.get(i).getFirstName());
		}
		return bookArr;
	}
	
	public static ArrayList<String> getCharacterNameArrayDATE(){
		for(int i = 0; i < characterArray.size()-1; i++) {
			int minimum = i;
			String minimumString = characterArray.get(i).getDateMade();
			for(int j = i + 1; j < characterArray.size(); j++) {
				if(compareDate(characterArray.get(j).getDateMade(), minimumString)) {
					minimum = j;
					minimumString = characterArray.get(j).getDateMade();
				}
			}
			if(minimum != i) {
				String temp = characterName.get(minimum);
				characterName.set(minimum, characterName.get(i));
				characterName.set(i, temp);
			}
		}
		return characterName;
	}

	//checks if date1 is SMALLER than date2
	private static boolean compareDate(String date1, String date2) {
		String[] date1arr = date1.split(", ");
		String[] date2arr = date2.split(", ");

		if((Integer.parseInt(date1arr[date1arr.length-1])>Integer.parseInt(date2arr[date2arr.length-1]))
				||(Integer.parseInt(date1arr[date1arr.length-1])<Integer.parseInt(date2arr[date2arr.length-1]))) {
			return Integer.parseInt(date1arr[date1arr.length-1])<Integer.parseInt(date2arr[date2arr.length-1]);
		}
		else if((Integer.parseInt(date1arr[date1arr.length-2])>Integer.parseInt(date2arr[date2arr.length-2]))
				||(Integer.parseInt(date1arr[date1arr.length-2])<Integer.parseInt(date2arr[date2arr.length-2]))){
			return Integer.parseInt(date1arr[date1arr.length-2])<Integer.parseInt(date2arr[date2arr.length-2]);
		}
		else {
			return Integer.parseInt(date1arr[0])<Integer.parseInt(date2arr[0]);
		}
	}

	public void setInformation() {
		characterInformation[0] = firstName;
		characterInformation[1] = lastName;
		characterInformation[2] = book;
		characterInformation[3] = series;
		characterInformation[4] = dateMade;
	}

	public void deleteFile() {
		deleted = character.delete();

		if(deleted == true) {
			System.out.println("Deleted");
		}
		else {
			System.out.println("Not deleted");
		}
		
		for(int i = 0; i < characterName.size(); i++) {
			if(characterName.get(i).equals(this.firstName + this.lastName)) {
				characterName.remove(i);
			}
			if((characterArray.get(i).getFirstName()+characterArray.get(i).getLastName())
					.equals(this.firstName + this.lastName)){
				characterArray.remove(i);
			}
		}
	}

	public void changeFile(){		

		try {
			FileWriter characterFileWriter = new FileWriter(character,false);

			BufferedWriter writer = new BufferedWriter(characterFileWriter);

			for(int i = 0; i < characterInformation.length; i++) {
				writer.write(characterInformation[i]);
				writer.newLine();
			}

			System.out.println("File: " + firstName + lastName + book + ".txt made");

			writer.close();
			characterFileWriter.close();

		}
		catch(IOException e) {
			System.out.println("File: " + firstName + lastName + book + ".txt not made");
		}
	}

	public String[] getInformation() {
		try {
			FileReader readCharacter = new FileReader(book);
			BufferedReader readBCharacter = new BufferedReader(readCharacter);

			for(int i = 0; i < characterInformation.length; i++) {
				characterInformation[i] = readBCharacter.readLine();
			}
			readBCharacter.close();
			readCharacter.close();
		}
		catch(IOException e) {
			System.out.println("ItemCharacter: getInformation Error");
		}
		return characterInformation;
	}

	private String standardizeDate(String longDate) {
		String[] actualDate;

		int date;
		int year;
		int month;
		String fullDate = "";

		try{

			actualDate = longDate.split(" ");

			if(actualDate.length != 3) {
				return "This isn't a valid date format";
			}
			else {
				date = Integer.parseInt(actualDate[0]);
				month = changeMonthtoNumber(actualDate[1]);
				year = Integer.parseInt(actualDate[2]);

				fullDate = date + ", " + month + ", " + year;
			}

		}
		catch(NumberFormatException e) {
			return "This isn't a valid date format";
		}

		return fullDate;

	}

	private int changeMonthtoNumber(String month) {

		try {
			int indexFound = 0;		

			month.toLowerCase();
			month.trim();

			for(int i = 0; i < monthsByNumber.length; i++) {
				if (month.equals(monthsByName[i])) {
					indexFound = i;
					break;
				}
			}

			return indexFound+1;
		}
		catch(InvalidParameterException e) {
			return Integer.parseInt(month);
		}
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getBookName() {
		return book;
	}

	public String getSeries() {
		return series;
	}	

	public String getDateMade() {
		return dateMade;
	}

	public String setFirstName(String newFirstName) {
		firstName = newFirstName;
		return firstName;
	}

	public String setLastName(String newLastName) {
		lastName = newLastName;
		return lastName;
	}

	public String setBook(String newBook) {
		book = newBook;
		return book;
	}

	public String setSeries(String newSeries) {
		series = newSeries;
		return series;
	}

	public String setDateMade(String newDateMade) {
		dateMade = newDateMade;
		standardizeDate(this.getDateMade());
		return this.dateMade;
	}

}
