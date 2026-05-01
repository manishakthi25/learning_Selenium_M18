package LEarning_TestNG;

import java.io.FileInputStream;
import java.time.Duration;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import generic_Utilities.File_utility;

public class Fetching_Data_From_Excel {

	@Test
	public void registerTest() throws Exception {
		
//Create a Java Representation Object for external file
	FileInputStream fis = new FileInputStream("./src/test/resources/testScriptData.xlsx");

//Open the Workbook in read mode (To fetch the Data)
	Workbook book = WorkbookFactory.create(fis);

//Traverse to the sheet by it's name
	Sheet sheet = book.getSheet("RegisterData");

//Traverse to the Row by using index
	Row row = sheet.getRow(1);
	
//Traverse to Cell by using index
	Cell cell = row.getCell(0);
	
//Fetch the Data from the Cell
	String gender = cell.toString();
	String firstName = row.getCell(1).getStringCellValue();
	String lastName = row.getCell(2).toString();
	String email = row.getCell(3).toString();
	String password = row.getCell(4).toString();
	String confirmPassword = row.getCell(5).toString();
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get(File_utility.getPropertyData("url"));
	driver.findElement(By.linkText("Register")).click();
	
	if (gender.equalsIgnoreCase("male")) {
	    driver.findElement(By.id("gender-male")).click();
	} else {
	     driver.findElement(By.id("gender-female")).click();
	}
	
	driver.findElement(By.id("FirstName")).sendKeys(firstName);
	driver.findElement(By.id("LastName")).sendKeys(lastName);
	driver.findElement(By.id("Email")).sendKeys(email);
	driver.findElement(By.id("Password")).sendKeys(password);
	driver.findElement(By.id("ConfirmPassword")).sendKeys(confirmPassword);
	Thread.sleep(4000);
	
	driver.findElement(By.id("register-button")).click();
	Thread.sleep(4000);
	driver.quit();
	}
}

