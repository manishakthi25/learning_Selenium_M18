package learning_Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_and_Drop {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Dell/OneDrive/DragandDrop.html");
		Thread.sleep(2000);
		
		Actions action = new Actions(driver);
		
		/*WebElement source = driver.findElement(By.xpath("//div[text()='Washington DC']"));
		WebElement destination = driver.findElement(By.xpath("//div[text()='USA']"));
		action.dragAndDrop(source, destination).perform();
		
		WebElement source2 = driver.findElement(By.xpath("//div[text() ='New Delhi']"));
		WebElement destination2 = driver.findElement(By.xpath("//div[text()='India']"));
		action.dragAndDrop(source2,destination2).perform();
		
		WebElement src3 = driver.findElement(By.xpath("//div[text()='Paris']"));
		WebElement des3 = driver.findElement(By.xpath("//div[text()='France']"));
		action.dragAndDrop(src3, des3).perform();
		
		WebElement src4 = driver.findElement(By.xpath("//div[text()='Tokyo']"));
		WebElement des4 = driver.findElement(By.xpath("//div[text()='Japan']"));
		action.dragAndDrop(src4, des4).perform();	
		
		WebElement germany = driver.findElement(By.xpath("//div[text()='Berlin']"));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", germany);
		Thread.sleep(1000);
		WebElement berlin = driver.findElement(By.xpath("//div[text()='Berlin']"));
		WebElement germany1 = driver.findElement(By.xpath("//div[text()='Germany']"));
		action.clickAndHold(berlin).moveToElement(germany1).release().build().perform();
		
		WebElement ottawa = driver.findElement(By.xpath("//div[text()='Ottawa']"));
		WebElement canada = driver.findElement(By.xpath("//div[text()='Canada']")); 
		action.clickAndHold(ottawa).moveToElement(canada).release().build().perform();
		*/
		
		
		/*WebElement germany = driver.findElement(By.xpath("//div[text()='Berlin']"));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", germany);
		Thread.sleep(1000);
		WebElement src5 = driver.findElement(By.xpath("//div[text()='Berlin']"));
		WebElement des5 = driver.findElement(By.xpath("//div[text()='Germany']"));
		action.dragAndDrop(src5, des5).perform();
		
		
		/*WebElement canada = driver.findElement(By.xpath("div[text()='Ottawa']"));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", canada);
		Thread.sleep(1000);
		WebElement src6 = driver.findElement(By.xpath("//div[text()='Ottawa']"));
		WebElement des6 = driver.findElement(By.xpath("//div[text()='Canada']"));
		action.dragAndDrop(src6, des6).perform();
		*/
		
		/*WebElement ottawa = driver.findElement(By.xpath("//div[text()='Ottawa']"));
		WebElement canada = driver.findElement(By.xpath("//div[text()='Canada']")); 
		action.clickAndHold(ottawa).moveToElement(canada).release().build().perform();
		*/
		
		String[] Capital = {"Washington DC", "New Delhi", "Berlin", "Paris", "Ottawa", "Tokyo"};
		String[] Countries = {"USA", "India", "Germany", "France", "Canada", "Japan"};
		
		for (int i = 0; i<Capital.length; i++) {
			
			WebElement source = driver.findElement(By.xpath("//div[text()= '" +Capital[i] + "']"));
			WebElement destination = driver.findElement(By.xpath("//div[text()='" +Countries[i] + "']"));
			
		}
			
		
	}

}
