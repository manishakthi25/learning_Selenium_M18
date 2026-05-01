package generic_Utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class File_utility {
	public static String getPropertyData(String key) {
		
		FileInputStream fis = null;
		try {			
			fis = new FileInputStream("./src/main/resources/commonData.properties");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		Properties property = new Properties();
		try {
			property.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return property.getProperty(key);
	}
	public static String getExcelData(String sheetName, int row, int cell) {
		FileInputStream fis = null;
		Workbook book = null;
		try {
			fis = new FileInputStream("./src/test/resources/testScriptData.xlsx");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		try {
			book = WorkbookFactory.create(fis);
		} catch (Exception e) {
			e.printStackTrace();		
		}
	return book.getSheet(sheetName).getRow(row).getCell(cell).toString();
	}
}

