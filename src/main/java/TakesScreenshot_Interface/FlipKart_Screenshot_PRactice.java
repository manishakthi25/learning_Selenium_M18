package TakesScreenshot_Interface;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class FlipKart_Screenshot_PRactice {
	public static void main(String[] args) throws IOException {
		
		System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		
		/*WebElement fk = driver.findElement(By.xpath("//div[@class ='RWJtE9 MgT0wK']"));
		File source = fk.getScreenshotAs(OutputType.FILE);
		File destination = new File("./screenshot/fkheader.png");
		FileHandler.copy(source, destination);
		
		
		WebElement fk2 = driver.findElement(By.xpath("//div[@class='zj_MPn k917Wb']"));
		File source2 = fk2.getScreenshotAs(OutputType.FILE);
		File destination2 = new File("./screenshot/fk2line.png");
		FileHandler.copy(source2, destination2);
*/		
		
		driver.findElement(By.className("lNPl8b")).sendKeys("Mobiles");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		WebElement fkm = driver.findElement(By.xpath("//div[@class='nZIRY7']"));
		File source = fkm.getScreenshotAs(OutputType.FILE);
		File destination = new File("./screenshot/fkm.png");
		FileHandler.copy(source, destination);
		
		

		
	}

}
