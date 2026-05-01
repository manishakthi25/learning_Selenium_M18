package xPath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Amazon_Laptop_Details {



	    public static void main(String[] args) throws InterruptedException {
	    	

	    	System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe");
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.amazon.in");

	        // Search Laptop
	        driver.findElement(By.xpath("//input[@id ='twotabsearchtextbox']")).sendKeys("Laptop", Keys.ENTER);
	        driver.findElement(By.xpath("//input[@Text ='submit']")).click();
	        Thread.sleep(3000);

	        // Laptop[1] Title
	        String title = driver.findElement(By.xpath("(//span[@class='a-size-medium a-color-base a-text-normal'])[1]")).getText();

	        // Price
	        String price = driver.findElement(By.xpath("(//span[@class='a-price-whole'])[1]")).getText();

	        // MRP
	        String mrp = driver.findElement(By.xpath("(//span[@class='a-price a-text-price'])[1]")).getText();

	        // Discount
	        String discount = driver.findElement(By.xpath("(//span[contains(text(),'% off')])[1]")).getText();

	        // Ratings
	        String ratings = driver.findElement(By.xpath("(//span[@class='a-icon-alt'])[1]")).getText();

	        System.out.println("Laptop Name : " + title);
	        System.out.println("MRP         : " + mrp);
	        System.out.println("Discount    : " + discount);
	        System.out.println("Price       : " + price);
	        System.out.println("Ratings     : " + ratings);

	        driver.quit();
	    }
	}
