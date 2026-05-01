package FindElements_Practices;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class FindElements_Methods_Practices {

	
	    public static void main(String[] args) throws InterruptedException {

	        // Step 1: Setup WebDriver
	        System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();
	        driver.get("https://demowebshop.tricentis.com/register");

	        // ---------- 1. ENTER DATA IN ALL TEXT FIELDS ----------

	        driver.findElement(By.id("FirstName")).sendKeys("Mani");
	        driver.findElement(By.id("LastName")).sendKeys("Sakthi");
	        driver.findElement(By.id("Email")).sendKeys("mani123@test.com");
	        driver.findElement(By.id("Password")).sendKeys("Test@123");
	        driver.findElement(By.id("ConfirmPassword")).sendKeys("Test@123");

	        Thread.sleep(1000);

	        // ---------- 2. CLICK ALL RADIO BUTTONS ----------

	        List<WebElement> radioButtons = driver.findElements(By.xpath("//input[@type='radio']"));

	        for (WebElement radio : radioButtons) {
	            radio.click();
	            Thread.sleep(500);
	        }

	        // ---------- 3. FETCH VALUE OF EVERY BUTTON ----------

	        List<WebElement> buttons = driver.findElements(By.xpath("//input[@type='submit'] | //button"));

	        System.out.println("Button Values:");

	        for (WebElement btn : buttons) {

	            // For <input> buttons
	            String value = btn.getAttribute("value");

	            // For <button> tags
	            if (value == null || value.isEmpty()) {
	                value = btn.getText();
	            }

	            System.out.println(value);
	        }

	        // Close browser
	        driver.quit();
	    }
	}


