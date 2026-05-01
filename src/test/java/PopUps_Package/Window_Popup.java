package PopUps_Package;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_Popup {
	public static void main (String[] args) throws InterruptedException{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		Thread.sleep(2000);
		
		try {
			driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
			
		} catch(NoSuchElementException e) {
			
		}
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Mobile", Keys.ENTER);
		driver.findElement(By.xpath("(//h2[@class='a-size-medium a-spacing-none a-color-base a-text-normal'])[1]")).click();
		
		//Fetch the Parent Window Id
		String parentHandle = driver.getWindowHandle();
		
		//Fetch All the Window Id's (Parent +Child)
		Set<String> WindowHandles = driver.getWindowHandles();
		
		//Remove the parent window Id from All Window Id's
		WindowHandles.remove(parentHandle);
		
		//To traverse in the Window Id's
		for (String Handle: WindowHandles) {
			
			//It will switch to Child Window 
			driver.switchTo().window(Handle);
				
			//To fetch the Title of Child Window 
			System.out.println(driver.getTitle());
			
			//It close the Child Window
			driver.close();
		}
	}

}
