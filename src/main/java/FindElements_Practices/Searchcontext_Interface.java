package FindElements_Practices;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Searchcontext_Interface {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		//WebElement into every text field
		List<WebElement> textFields = driver.findElements(By.xpath("//input[@type ='text']"));
		
		for (int i = 0; i<textFields.size(); i++) {
			
			textFields.get(i).sendKeys("Hello");
		}
		
		List<WebElement> radioButtons = driver.findElements(By.xpath("//input[@type = 'radio']"));
		
		for(int i =0; i< radioButtons.size(); i++) {
			
			radioButtons.get(i).click();
			Thread.sleep(2000);
			
		}
		List<WebElement> buttons = driver.findElements(By.xpath("//input[@type = 'button' or @type='submit']"));
		for (int i =0; i< buttons.size(); i++) {
			
			String text = buttons.get(i).getAttribute("value");
			
			System.out.println(text);
				
			}			
		}
}
