import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Item {

	public static void setItem() {
		String typeOfItem = "";
		for(int i = 0; i < getFilesNames().size(); i++) {
			File file = new File(getFilesPaths().get(i));
			String[] fileName = getFilesNames().get(i).split(", ");
			ArrayList<String> tempData = readFile(file);
			typeOfItem = fileName[0].toLowerCase();
			if(typeOfItem.equals("series")) {
				ItemSeries tempSeries = new ItemSeries(tempData.get(0), tempData.get(1), tempData.get(2),
						tempData.get(3), tempData.get(4), tempData.get(5), true);
				System.out.println("Made: " + tempSeries.getName());
			}
			else if(typeOfItem.equals("event")) {
				ItemEvent tempEvent = new ItemEvent(tempData.get(0), tempData.get(1), tempData.get(2),
						tempData.get(3), tempData.get(4));
				System.out.println("Made: " + tempEvent.getName());
			}
			else if(typeOfItem.equals("book")) {
				ItemBook tempBook = new ItemBook(tempData.get(0), tempData.get(1), tempData.get(2),
						tempData.get(3), tempData.get(4), tempData.get(5));
				System.out.println("Made: " + tempBook.getName());
			}
			else if(typeOfItem.equals("character")) {
				ItemCharacter tempCharacter = new ItemCharacter(tempData.get(0), tempData.get(1), tempData.get(2),
						tempData.get(3), tempData.get(4));
				System.out.println("Made: " + tempCharacter.getFirstName());
			}

		}
	}

	private static ArrayList<String> readFile(File file){
		ArrayList<String> readFile = new ArrayList<String>();
		try {
			FileReader fReader = new FileReader(file);
			BufferedReader bReader = new BufferedReader(fReader);
			String lineTemp;
			while((lineTemp = bReader.readLine()) != null) {
				readFile.add(lineTemp);
			}
			fReader.close();
			bReader.close();
		}
		catch(IOException e) {
			System.out.println("Item: readFile Error");
		}		
		return readFile;
	}

	private static ArrayList<String> getFilesPaths() {
		ArrayList<String> directories = new ArrayList<String>();
		File dir = new File(System.getProperty("user.dir"));
		File[] listOfFiles = dir.listFiles();

		for(int i = 0; i < listOfFiles.length; i++) {
			if(listOfFiles[i].isFile() && !(listOfFiles[i].getName().equals(".classpath") || listOfFiles[i].getName().equals(".project"))) {
				directories.add(listOfFiles[i].getAbsolutePath());
			}
		}
		return directories;
	}

	private static ArrayList<String> getFilesNames(){
		ArrayList<String> fileNames = new ArrayList<String>();
		File dir = new File(System.getProperty("user.dir"));
		File[] listOfFiles = dir.listFiles();

		for(int i = 0; i < listOfFiles.length; i++) {
			if(listOfFiles[i].isFile() &&!(listOfFiles[i].getName().equals(".classpath") || 
					listOfFiles[i].getName().equals(".project"))) {
				fileNames.add(listOfFiles[i].getName());
			}
		}
		return fileNames;
	}



}
