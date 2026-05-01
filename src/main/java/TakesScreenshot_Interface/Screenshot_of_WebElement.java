package TakesScreenshot_Interface;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot_of_WebElement {
	
	public static void main (String[] args) throws IOException {
		
		System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		WebElement login = driver.findElement(By.xpath("//div[@class ='_6luv _52jv']"));
		File source = login.getScreenshotAs(OutputType.FILE);
		File destination = new File("./screenshot/loginForm.png");
		FileHandler.copy(source, destination);
		driver.quit();
		
	}

}
