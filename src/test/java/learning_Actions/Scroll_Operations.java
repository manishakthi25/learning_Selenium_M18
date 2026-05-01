package learning_Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scroll_Operations {
	public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
        Thread.sleep(2000);
        
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Mobile",Keys.ENTER);
        WebElement mobile = driver.findElement(By.xpath("//h2[@class='a-size-medium a-spacing-none a-color-base a-text-normal'][1]"));
        
        Actions action = new Actions(driver);
        //action.scrollByAmount(0, 300).perform();
        
        action.scrollToElement(mobile).perform();
        
        

	}
}
