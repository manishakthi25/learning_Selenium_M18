package learning_Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Double_Click {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		Actions action = new Actions(driver);
		WebElement element = driver.findElement(By.xpath("//strong[text() = 'Newsletter']"));
		action.doubleClick(element).perform();
		Thread.sleep(1000);
		
		WebElement element1 = driver.findElement(By.xpath("//span[text()='Sign up for our newsletter:']"));	
		action.doubleClick(element1).perform();
	}

}
