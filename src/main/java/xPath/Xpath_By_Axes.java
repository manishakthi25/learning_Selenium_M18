package xPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_By_Axes {
	

	public static void main(String [] args)  throws Exception {
		
		System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("Samsung S24");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.findElement(By.xpath("//div[text() ='Samsung Galaxy S24 5G Snapdragon (Marble Gray, 256 GB)']")).getText();
		//System.out.print(name);
		driver.findElement(By.xpath("//div[text()='Samsung Galaxy S24 5G Snapdragon (Marble Gray, 256 GB)']"
				+ "/ancestor::div[@class='hZ3P6w DeU9vF']/descendant::div[@class='hZ3P6w DeU9vF']")).getText();
		//System.out.println(price);
		
	}

}
