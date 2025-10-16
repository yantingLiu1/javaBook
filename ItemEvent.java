import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;
//NOTES and IMAGE
public class ItemEvent{

	private String name;
	private String book;
	private String series;
	private String timing;
	private String dateMade;
	private boolean deleted;

	private File event;

	private static ArrayList<String> eventName = new ArrayList<String>();
	private static ArrayList<ItemEvent> eventArray = new ArrayList<ItemEvent>();

	private int[] monthsByNumber = new int[12];
	private String[] monthsByName = {"january", "february", "march", "april", "may", "june", "july", "august", "september"
			, "october", "november", "december"};
	private String[] eventInformation =  new String[5];

	ItemEvent(String nameTemp, String bookTemp, String seriesTemp, String timingTemp, String dateMadeTemp){
		this.name = nameTemp;
		this.book = bookTemp;
		this.series = seriesTemp;
		this.timing = timingTemp;
		this.dateMade = dateMadeTemp;
					
		event = new File("event, " + name + book + ".txt");
		eventName.add(name);
		eventArray.add(this);

		this.setInformation();
		this.changeFile();
	}
	
	public void changeObjectInformation(String nameTemp, String bookTemp, String seriesTemp, String timingTemp, String dateMadeTemp) {
		this.setName(nameTemp);
		this.setBook(bookTemp);
		this.setSeries(seriesTemp);
		this.setTiming(timingTemp);
		this.setDateMade(dateMadeTemp);
		
		this.deleteFile();
		event = new File("event, " + name + book + ".txt");
		this.setInformation();
		this.changeFile();
		eventName.add(this.name);
		eventArray.add(this);
	}

	public void deleteFile() {
		deleted = this.event.delete();

		if(deleted == true) {
			System.out.println("Deleted");
		}
		else {
			System.out.println("Not deleted");
		}
		for(int i = 0; i < eventName.size(); i++) {
			if(eventName.get(i).equals(this.name)) {
				eventName.remove(i);
			}
			if(eventArray.get(i).getName().equals(this.name)) {
				eventArray.remove(i);
			}
		}
		
	}

	public static ArrayList<String> getEventNameArray(){
		return eventName;
	}

	public static void clearSeriesNameArray() {
		eventName.clear();
	}
	
	public static boolean searchName(String x) {
		for(int i = 0; i < getEventNameArrayALPHA().size(); i++) {
			if(x.equals(getEventNameArrayALPHA().get(i))) {
				return true;
			}
		}
		
		return false;
	}
	

	public static ArrayList<String> getEventNameArrayBOOK(){

		ArrayList<String> bookArr  = new ArrayList<String>();

		for(int i = 0; i < eventArray.size()-1; i++) {
			int minimum = i;
			String minimumString = eventArray.get(i).getBookName();
			for(int j = i + 1; j < eventArray.size(); j++) {
				if(eventArray.get(j).getBookName().compareTo(minimumString) < 0) {
					minimum = j;
					minimumString = eventArray.get(j).getBookName();
				}
			}
			if(minimum != i) {
				ItemEvent temp = eventArray.get(minimum);
				eventArray.set(minimum, eventArray.get(i));
				eventArray.set(i, temp);
			}
		}

		for(int i = 0; i < eventArray.size(); i++) {
			bookArr.add(eventArray.get(i).getName());
		}
		return bookArr;
	}

	public static ArrayList<String> getEventNameArrayALPHA(){
		for(int i = 0; i < eventName.size()-1; i++) {
			int minimum = i;
			String minimumString = eventName.get(i);
			for(int j = i + 1; j < eventName.size(); j++) {
				if(eventName.get(j).compareTo(minimumString) < 0) {
					minimum = j;
					minimumString = eventName.get(j);
				}
			}
			if(minimum != i) {
				String temp = eventName.get(minimum);
				eventName.set(minimum, eventName.get(i));
				eventName.set(i, temp);
			}
		}
		return eventName;
	}

	public static ArrayList<String> getEventNameArrayDATE(){
		for(int i = 0; i < eventArray.size()-1; i++) {
			int minimum = i;
			String minimumString = eventArray.get(i).getDateMade();
			for(int j = i + 1; j < eventArray.size(); j++) {
				if(compareDate(eventArray.get(j).getDateMade(), minimumString)) {
					minimum = j;
					minimumString = eventArray.get(i).getDateMade();
				}
			}
			if(minimum != i) {
				String temp = eventName.get(minimum);
				eventName.set(minimum, eventName.get(i));
				eventName.set(i, temp);
			}
		}
		return eventName;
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


	public void setInformation() {
		eventInformation[0] = name;
		eventInformation[1] = book;
		eventInformation[2] = series;
		eventInformation[3] = timing;
		eventInformation[4] = dateMade;
	}

	public void changeFile(){		
		try {
			event.renameTo(new File("event, " + name + book + ".txt"));
			
			FileWriter characterFileWriter = new FileWriter(event, false);

			BufferedWriter writer = new BufferedWriter(characterFileWriter);

			for(int i = 0; i < eventInformation.length; i++) {
				writer.write(eventInformation[i]);
				writer.newLine();
			}

			System.out.println("File: " + name + book + ".txt changed");
			
			writer.close();
			characterFileWriter.close();

		}
		catch(IOException e) {
			System.out.println("File: " + name + book + ".txt not made");
		}
	}

	public String[] getInformation() {
		try {
			FileReader readEvent = new FileReader(series);
			BufferedReader readBEvent = new BufferedReader(readEvent);

			for(int i = 0; i < eventInformation.length; i++) {
				eventInformation[i] = readBEvent.readLine();
			}
			readEvent.close();
			readBEvent.close();
		}
		catch(IOException e) {
			System.out.println("ItemEvent: getInformation Error");
		}
		return eventInformation;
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
	
	public static ArrayList<ItemEvent> getEventArray() {
		return eventArray;
	}

	public String getName() {
		return name;
	}

	public String getBookName() {
		return book;
	}

	public String getSeries() {
		return series;
	}	

	public String getTiming() {
		return timing;
	}

	public String getDateMade() {
		return standardizeDate(dateMade);
	}

	public String setName(String newname) {
		this.name = newname;
		return this.name;
	}

	public String setBook(String newBook) {
		this.book = newBook;
		return this.book;
	}

	public String setSeries(String newSeries) {
		this.series = newSeries;
		return this.series;
	}

	public String setTiming(String newTiming) {
		this.timing = newTiming;
		return this.timing;
	}

	public String setDateMade(String newDateMade) {
		this.dateMade = newDateMade;
		standardizeDate(this.getDateMade());
		return this.dateMade;
	}


}
