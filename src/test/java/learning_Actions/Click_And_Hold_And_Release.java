package learning_Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Click_And_Hold_And_Release {
	public static void main (String [] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		Thread.sleep(2000);
		
		Actions action = new Actions(driver);
		WebElement circle = driver.findElement(By.id("circle"));
		action.clickAndHold(circle).perform();
		Thread.sleep(2000);
		action.release().perform();
		
	}

}
