import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
//NOTES
public class ItemSeries{

	private String name;
	private String author;
	private String pubDate;
	private String startDate;
	private String lastDate;
	private String dateMade;

	private boolean finishedRead;
	private boolean deleted;

	private static ArrayList<String> seriesName = new ArrayList<String>();
	private static ArrayList<ItemSeries> seriesArray = new ArrayList<ItemSeries>();

	private File series;

	private int[] monthsByNumber = new int[12];
	private String[] monthsByName = {"january", "february", "march", "april", "may", "june", "july", "august", "september"
			, "october", "november", "december"};
	private String[] seriesInformation = new String[7];
	private int[] seriesNumber = new int[6];
	
	ItemSeries(String nameTemp, String authorTemp, String pubDateTemp, String startDateTemp, String lastDateTemp, String dateMadeTemp
			, Boolean finishedReadTemp){

		this.name = nameTemp;
		this.author = authorTemp;
		this.pubDate = pubDateTemp;
		this.startDate = startDateTemp;
		this.lastDate = lastDateTemp;
		this.dateMade = dateMadeTemp;
		this.finishedRead = finishedReadTemp;
		
		series = new File("series, "+name + author + ".txt");
		
		for(int i = 0; i < seriesNumber.length; i++) {
			seriesNumber[i] = i;
		}
		
		this.setInformation();
		this.changeFile();
		
		seriesName.add(this.name);
		seriesArray.add(this);

	}	
	
	//without boolean
	public void changeObjectInformation(String nameTemp, String authorTemp, String pubDateTemp, String startDateTemp, String lastDateTemp, String dateMadeTemp
			, Boolean finishedReadTemp) {
		this.setName(nameTemp);
		this.setAuthor(authorTemp);
		this.setPubDate(pubDateTemp);
		this.setStartDate(startDateTemp);
		this.setLastDate(lastDateTemp);
		this.setDateMade(dateMadeTemp);
		this.setFinishedRead(finishedReadTemp); 
		
		this.deleteFile();
		series = new File("series, "+name + author + ".txt");
		this.setInformation();
		this.changeFile();
		seriesName.add(this.name);
		seriesArray.add(this);
	}
	
	public void changeObjectInformation(String nameTemp, String authorTemp, String pubDateTemp, 
			String startDateTemp, String lastDateTemp, String dateMadeTemp) {
		this.setName(nameTemp);
		this.setAuthor(authorTemp);
		this.setPubDate(pubDateTemp);
		this.setStartDate(startDateTemp);
		this.setLastDate(lastDateTemp);
		this.setDateMade(dateMadeTemp);
		this.setInformation();
		this.changeFile();
		
	}
	
	//returns 1 if str1 is 'greater' than str2
	//returns 0 if str1 is 'less' than str2
	//return -1 if str1 is the same as str2
	private static int compareString(String str1, String str2) {
		str1.toLowerCase();
		str2.toLowerCase();
		
		char[] str1Char = str1.toCharArray();
		char[] str2Char = str2.toCharArray();
		
		for(int i = 0; i < str1Char.length; i++) {
			for(int j = 0; j < str2Char.length; j++) {
				if(str1Char[i] < str2Char[j]) {
					return 0;
				}
				else if(str1Char[i] > str2Char[j]){
					return 1;
				}
			}
		}
		return -1;
	}
		
	
	public static boolean searchName(String x) {
		for(int i = 0; i < getSeriesNameArrayALPHA().size(); i++) {
			if(x.equals(getSeriesNameArrayALPHA().get(i))) {
				return true;
			}
		}
		return false;
	}

	public void setInformation() {
		seriesInformation[0] = this.name;
		seriesInformation[1] = this.author;
		seriesInformation[2] = this.pubDate;
		seriesInformation[3] = this.startDate;
		seriesInformation[4] = this.lastDate;
		seriesInformation[5] = this.dateMade;
		seriesInformation[6] = String.valueOf(finishedRead);
	}

	public static ArrayList<String> getSeriesNameArrayALPHA(){
		for(int i = 0; i < seriesName.size()-1; i++) {
			int minimum = i;
			String minimumString = seriesName.get(i);
			for(int j = i + 1; j < seriesName.size(); j++) {
				if(seriesName.get(j).compareTo(minimumString) < 0) {
					minimum = j;
					minimumString = seriesName.get(j);
				}
			}
			if(minimum != i) {
				String temp = seriesName.get(minimum);
				seriesName.set(minimum, seriesName.get(i));
				seriesName.set(i, temp);
			}
		}
		return seriesName;
	}

	public static ArrayList<String> getSeriesNameArrayAUTHOR(){
		
		ArrayList<String> authorArr  = new ArrayList<String>();

		for(int i = 0; i < seriesArray.size()-1; i++) {
			int minimum = i;
			String minimumString = seriesArray.get(i).getAuthor();
			for(int j = i + 1; j < seriesArray.size(); j++) {
				if(seriesArray.get(j).getAuthor().compareTo(minimumString) < 0) {
					minimum = j;
					minimumString = seriesArray.get(j).getAuthor();
				}
			}
			if(minimum != i) {
				ItemSeries temp = seriesArray.get(minimum);
				seriesArray.set(minimum, seriesArray.get(i));
				seriesArray.set(i, temp);
			}
		}
		
		for(int i = 0; i < seriesArray.size(); i++) {
			authorArr.add(seriesArray.get(i).getName());
		}
		return authorArr;
	}

	public static ArrayList<String> getSeriesNameArray(){
		return seriesName;
	}

	public static void showFiles() {
		File dir = new File("C:\\Users\\meow0\\Desktop\\InternalAssessment\\InternalAssessmentVersion5");
		File[] listOfFiles = dir.listFiles();
		for(int i = 0; i < listOfFiles.length; i++) {
			if(listOfFiles[i].isFile() && !(listOfFiles[i].getName().equals(".classpath") || listOfFiles[i].getName().equals(".project"))) {
				System.out.println("File: " + listOfFiles[i].getName());
			}
		}
	}
	
	public static void setSeriesArray() {
		
	}
	
	public static ItemSeries getItemSeries(int index) {
		for(int i = 0; i < seriesName.size(); i++) {
			if(seriesName.get(i).equals(seriesArray.get(i).getName())) {
				return seriesArray.get(i);
			}
		}

		return seriesArray.get(0);
	}

	public static void clearSeriesNameArray() {
		seriesName.clear();
	}

	public void changeFile(){		
		try {
			FileWriter seriesFileWriter = new FileWriter(series, false);

			BufferedWriter writer = new BufferedWriter(seriesFileWriter);
			
			for(int i = 0; i < this.seriesInformation.length; i++) {
				writer.write(this.seriesInformation[i]);
				writer.newLine();
			}

			System.out.println("File: " + name + author + "series" + ".txt made");

			writer.close();
			seriesFileWriter.close();

		}
		catch(IOException e) {
			System.out.println("File: " + name + author + "series" + ".txt not made");
		}
	}

	public void deleteFile() {
		deleted = this.series.delete();

		if(deleted == true) {
			System.out.println("Deleted");
		}
		else {
			System.out.println("Not deleted");
		}
		
		for(int i = 0; i < seriesName.size(); i++) {
			if(seriesName.get(i).equals(this.name)) {
				seriesName.remove(i);
			}
			if(seriesArray.get(i).getName().equals(this.name)) {
				seriesArray.remove(i);
			}
		}
	}

	public String[] getInformation() {
		try {
			FileReader readSeries = new FileReader(series);
			BufferedReader readBSeries = new BufferedReader(readSeries);

			for(int i = 0; i < seriesInformation.length; i++) {
				seriesInformation[i] = readBSeries.readLine();
			}
			readSeries.close();
			readBSeries.close();
		}
		catch(IOException e) {
			System.out.println("Item Series: getInformation Error");
		}
		return seriesInformation;
	}

	public static ArrayList<String> getSeriesNameArrayDATE(){
		for(int i = 0; i < seriesArray.size()-1; i++) {
			int minimum = i;
			String minimumString = seriesArray.get(i).getLastDate();
			for(int j = i + 1; j < seriesArray.size(); j++) {
				if(compareDate(seriesArray.get(j).getLastDate(), minimumString)) {
					minimum = j;
					minimumString = seriesArray.get(j).getLastDate();
				}
			}
			if(minimum != i) {
				String temp = seriesName.get(minimum);
				seriesName.set(minimum, seriesName.get(i));
				seriesName.set(i, temp);
			}
		}
		return seriesName;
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

	private String standardizeDate(String longDate) {
		String[] actualDate;

		int date;
		int year;
		int month;
		String fullDate;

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
	
	public static ArrayList<ItemSeries> getSeriesArray(){
		return seriesArray;
	}

	public String getName() {
		return this.name;
	}

	public String getAuthor() {
		return this.author;
	}

	public String getPubDate() {
		return this.standardizeDate(pubDate);
	}

	public String getStartDate() {
		return this.standardizeDate(startDate);
	}

	public String getLastDate() {
		return this.standardizeDate(lastDate);
	}

	public String getDateMade() {
		return this.standardizeDate(dateMade);
	}

	public boolean getFinishedRead() {
		return this.finishedRead;
	}

	public String setName(String newName) {
		name = newName;
		return name;
	}

	public String setAuthor(String newAuthor) {
		author = newAuthor;
		return author;
	}

	public String setPubDate(String newPubDate) {
		pubDate = newPubDate;
		standardizeDate(this.getPubDate());
		return this.getPubDate();
	}

	public String setStartDate(String newStartDate) {
		startDate = newStartDate;
		standardizeDate(this.getStartDate());
		return this.startDate;
	}

	public String setLastDate(String newLastDate) {
		lastDate = newLastDate;
		standardizeDate(this.getLastDate());
		return this.lastDate;
	}

	public String setDateMade(String newDateMade) {
		dateMade = newDateMade;
		standardizeDate(this.getDateMade());
		return this.dateMade;
	}

	public boolean setFinishedRead(Boolean newFinishedRead) {
		finishedRead = newFinishedRead;
		return finishedRead;
	}

}
