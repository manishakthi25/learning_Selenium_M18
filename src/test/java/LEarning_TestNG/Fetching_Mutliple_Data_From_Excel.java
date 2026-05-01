package LEarning_TestNG;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import generic_Utilities.File_utility;

public class Fetching_Mutliple_Data_From_Excel {
	
	@DataProvider
	public String[][] registerDataProvider() throws Exception {
		
		FileInputStream fis = new FileInputStream("./src/test/resources/testScriptData.xlsx");
		Workbook book = WorkbookFactory.create(fis);
		Sheet sheet = book.getSheet("MultipleRegister");
		
		int rowCount = sheet.getPhysicalNumberOfRows();
		int cellCount = sheet.getRow(0).getPhysicalNumberOfCells();
		
		String[][] data = new String[rowCount -1] [cellCount];
		
		for (int i =1; i< rowCount; i++) {
			for (int j = 0; j<cellCount; j++) {
				
				data[i -1][j] = sheet.getRow(i).getCell(j).toString();
			}
		}
		return data;
	}
	@Test(dataProvider = "registerDataProvider")
	
	public void registerTest(String gender, String firstName, String lastName, String email, 
			String password, String confirmPassword) throws InterruptedException {
		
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
