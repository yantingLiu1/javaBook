import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;
//NOTES
public class ItemBook{

	private String name;
	private String author;
	private String series;
	private String pubDate;
	private String lastDate;
	private String dateMade;
	
	private boolean finishedRead;
	private boolean deleted;
	
	private File book;

	private static ArrayList<String> bookName = new ArrayList<String>();
	private static ArrayList<ItemBook> bookArray = new ArrayList<ItemBook>();
	
	private int[] monthsByNumber = new int[12];
	private String[] monthsByName = {"january", "february", "march", "april", "may", "june", "july", "august", "september"
			, "october", "november", "december"};
	private String[] bookInformation = new String[6];

	ItemBook(String nameTemp, String authorTemp, String seriesTemp, String pubDateTemp, String lastDateTemp, String dateMadeTemp){

		this.name = nameTemp;
		this.author = authorTemp; 
		this.series = seriesTemp;
		this.pubDate = pubDateTemp;
		this.lastDate = lastDateTemp;
		this.dateMade = dateMadeTemp;
		book = new File("book, "+name + author + ".txt");
		bookName.add(name);
		bookArray.add(this);

		this.setInformation();
		this.changeFile();

	}
	
	public static ArrayList<ItemBook> getBookArray(){
		return bookArray;
	}
	
	public void changeObjectInformation(String nameTemp, String authorTemp, String seriesTemp, String pubDateTemp, String lastDateTemp, String dateMadeTemp
			, Boolean finishedReadTemp) {
		this.setName(nameTemp);
		this.setAuthor(authorTemp);
		this.setSeries(seriesTemp);
		this.setPubDate(pubDateTemp);
		this.setLastDate(lastDateTemp);
		this.setDateMade(dateMadeTemp);
		this.setFinishedRead(finishedReadTemp);
		
		this.deleteFile();
		book = new File("book, "+name + author + ".txt");
		this.setInformation();
		this.changeFile();
		bookName.add(name);
		bookArray.add(this);
	}

	public static ItemBook getItemBook(int index) {
		for(int i = 0; i < bookName.size(); i++) {
			if(bookName.get(i).equals(bookArray.get(i).getName())) {
				return bookArray.get(i);
			}
		}

		return bookArray.get(0);
	}
	
	public void setInformation() {
		bookInformation[0] = name;
		bookInformation[1] = author;
		bookInformation[2] = series;
		bookInformation[3] = pubDate;
		bookInformation[4] = lastDate;
		bookInformation[5] = dateMade;
	}
	
	public String getFilePath() {
		return book.getAbsolutePath();
	}
	
	public void deleteFile() {
		deleted = book.delete();

		if(deleted == true) {
			System.out.println("Deleted");
		}
		else {
			System.out.println("Not deleted");
		}
		for(int i= 0; i < bookName.size(); i++) {
			if(bookName.get(i).equals(this.name)) {
				bookName.remove(i);
			}
			if(bookArray.get(i).getName().equals(this.name)){
				bookArray.remove(i);
			}
		}
	}
	
	public static ArrayList<String> getBookNameArray(){
		return bookName;
	}

	public static void clearSeriesNameArray() {
		bookName.clear();
	}
	
	public static boolean searchName(String x) {
		for(int i = 0; i < getBookNameArrayALPHA().size(); i++) {
			if(x.equals(getBookNameArrayALPHA().get(i))) {
				return true;
			}
		}
		
		return false;
	}
	
	
	public static ArrayList<String> getBookNameArrayAUTHOR(){
		
		ArrayList<String> authorArr  = new ArrayList<String>();

		for(int i = 0; i < bookArray.size()-1; i++) {
			int minimum = i;
			String minimumString = bookArray.get(i).getAuthor();
			for(int j = i + 1; j < bookArray.size(); j++) {
				if(bookArray.get(j).getAuthor().compareTo(minimumString) < 0) {
					minimum = j;
					minimumString = bookArray.get(j).getAuthor();
				}
			}
			if(minimum != i) {
				ItemBook temp = bookArray.get(minimum);
				bookArray.set(minimum, bookArray.get(i));
				bookArray.set(i, temp);
			}
		}
		
		for(int i = 0; i < bookArray.size(); i++) {
			authorArr.add(bookArray.get(i).getName());
		}
		return authorArr;
	}
	
	public static ArrayList<String> getBookNameArrayALPHA(){
		for(int i = 0; i < bookName.size()-1; i++) {
			int minimum = i;
			String minimumString = bookName.get(i);
			for(int j = i + 1; j < bookName.size(); j++) {
				if(bookName.get(j).compareTo(minimumString) < 0) {
					minimum = j;
					minimumString = bookName.get(j);
				}
			}
			if(minimum != i) {
				String temp = bookName.get(minimum);
				bookName.set(minimum, bookName.get(i));
				bookName.set(i, temp);
			}
		}
		return bookName;
	}
	

	public static ArrayList<String> getBookNameArrayDATE(){
		for(int i = 0; i < bookArray.size()-1; i++) {
			int minimum = i;
			String minimumString = bookArray.get(i).getLastDate();
			for(int j = i + 1; j < bookArray.size(); j++) {
				if(compareDate(bookArray.get(j).getLastDate(), minimumString)) {
					minimum = j;
					minimumString = bookArray.get(i).getLastDate();
				}
			}
			if(minimum != i) {
				String temp = bookName.get(minimum);
				bookName.set(minimum, bookName.get(i));
				bookName.set(i, temp);
			}
		}
		return bookName;
	}

	//checks if date1 is SMALLER than date2
	private static boolean compareDate(String date1, String date2) {
		String[] date1arr = date1.split(", ");
		String[] date2arr = date2.split(", ");

		if(Integer.parseInt(date1arr[date1arr.length-1])>Integer.parseInt(date2arr[date2arr.length-1])
				||Integer.parseInt(date1arr[date1arr.length-1])<Integer.parseInt(date2arr[date2arr.length-1])) {
			return Integer.parseInt(date1arr[date1arr.length-1])<Integer.parseInt(date2arr[date2arr.length-1]);
		}
		else if(Integer.parseInt(date1arr[date1arr.length-2])>Integer.parseInt(date2arr[date2arr.length-2])
				||Integer.parseInt(date1arr[date1arr.length-2])<Integer.parseInt(date2arr[date2arr.length-2])){
			return Integer.parseInt(date1arr[date1arr.length-2])<Integer.parseInt(date2arr[date2arr.length-2]);
		}
		else {
			return Integer.parseInt(date1arr[0])<Integer.parseInt(date2arr[0]);
		}
	}
	

	public void changeFile(){		

		try {


			FileWriter bookFileWriter = new FileWriter(book,false);

			BufferedWriter writer = new BufferedWriter(bookFileWriter);

			for(int i = 0; i < bookInformation.length; i++) {
				writer.write(bookInformation[i]);
				writer.newLine();
			}

			System.out.println("File: " + name + author + ".txt changed");

			writer.close();
			bookFileWriter.close();

		}
		catch(IOException e) {
			System.out.println("File: " + name + author + ".txt not made");
		}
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
	
	public String[] getInformation() {
		try {
			FileReader readBook = new FileReader(book);
			BufferedReader readBBook = new BufferedReader(readBook);

			for(int i = 0; i < bookInformation.length; i++) {
				bookInformation[i] = readBBook.readLine();
			}
			readBook.close();
			readBBook.close();
		}
		catch(IOException e) {
			System.out.println("ItemBook: getInformation Error");
		}
		return bookInformation;
	}
	
	public void printBookInformation() {
		for(int i = 0; i < bookInformation.length; i++) {
			System.out.println(bookInformation[i]);
		}
	}

	public String getName() {
		return name;
	}

	public String getAuthor() {
		return author;
	}

	public String getPubDate() {
		return this.standardizeDate(pubDate);
	}

	public String getSeries() {
		return series;
	}

	public String getLastDate() {
		return this.standardizeDate(lastDate);
	}

	public String getDateMade() {
		return this.standardizeDate(dateMade);
	}

	public boolean getFinishedRead() {
		return finishedRead;
	}

	public String setName(String newName) {
		this.name = newName;
		return name;
	}

	public String setAuthor(String newAuthor) {
		this.author = newAuthor;
		return author;
	}

	public String setPubDate(String newPubDate) {
		this.pubDate = newPubDate;
		standardizeDate(this.getPubDate());
		return this.getPubDate();
	}

	public String setSeries(String newSeries) {
		this.series = newSeries;
		return this.series;
	}

	public String setLastDate(String newLastDate) {
		this.lastDate = newLastDate;
		standardizeDate(this.getLastDate());
		return this.lastDate;
	}

	public String setDateMade(String newDateMade) {
		this.dateMade = newDateMade;
		standardizeDate(this.getDateMade());
		return this.dateMade;
	}

	public boolean setFinishedRead(Boolean newFinishedRead) {
		this.finishedRead = newFinishedRead;
		return finishedRead;
	}

}
