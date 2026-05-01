package PopUps_Package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class javaScript_Alert {
	public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//input[@value='search']")).click();
	Thread.sleep(2000);
	
	//Handle the Alert
	driver.switchTo().alert().accept(); //OK
	Thread.sleep(2000);
	
	driver.findElement(By.linkText("Log in")).click();
	
	}
}