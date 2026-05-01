/*package demo;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Register {
	
	@Test 
	public void registerTest() throws Exception {
		
//Steps to generate Report
		ExtentSparkReporter spark = new ExtentSparkReporter("./src/test/resources/reports/registerTestReport.html");
	    ExtentReports report = new ExtentReports();
	    report.attachReporter(spark);
	    ExtentTest test = report.createTest("registerTest");

//Steps for Properties file
	    FileInputStream fis = new FileInputStream("./src/main/resources/commonData.properties");
	    Properties prop = new Properties();
	    prop.load(fis);
	    
	   
//Steps for Excel File
	    FileInputStream fis2 = new FileInputStream("./src/test/resources/testScriptData.xlsx");
	    Workbook book = WorkbookFactory.create(fis2);
	    Sheet sheet = book.getSheet("RegData");
	    Row row = sheet.getRow(1);
	    
//System.setProperty("webdriver.Chrome.driver","./folder/chromedriver.exe");
	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	    driver.get(prop.getProperty("url"));
	    
	    test.log(Status.INFO, "Welcome Page Opened Successfully....");
	    Assert.assertEquals(driver.getTitle(),"Demo Web Shop", "Validating Welcome Page");
	    driver.findElement(By.linkText("Register")).click();
	    test.log(Status.INFO, "Register Page opened Successfully....");
	    Assert.assertEquals(driver.getCurrentUrl().contains("register"), true);
	    
	    if(row.getCell(0).toString().equalsIgnoreCase("male")) {
	    	
	    	driver.findElement(By.id("gender-male")).click();
	    } else {
	    	driver.findElement(By.id("gender - female")).click();
	    }
	    driver.findElement(By.xpath("//input[@class = 'text-box single-line'][1]")).sendKeys(row.getCell(1).toString());
	    driver.findElement(By.xpath("//input[contains(@class, 'test-box') and @name='LastName']")).sendKeys(row.)
	    
	    
	}

}*/
