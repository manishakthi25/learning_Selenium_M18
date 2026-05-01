package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice_company_fortune {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);

		driver.findElement(By.name("q")).sendKeys("Laptop", Keys.ENTER);
		driver.findElement(By.xpath(("//button[@type = 'submit']"))).click();

		String productName = driver.findElement(By.xpath("//div[@class='RG5Slk'])[3]")).getText();
		driver.findElement(By.xpath("//div[@class='RG5Slk'])[3]")).click();
		for (String WindowHandle : driver.getWindowHandles()) {
			WebDriver window = driver.switchTo().window(WindowHandle);
		}

		String detailName = driver.findElement(By.xpath("//span[@clss = 'v1zwn21r v1zwn24 _1psv1zeb9 _1psv1ze0']"))
				.getText();
		String price = driver.findElement(By.xpath("//div[@class = 'v1zwn21k v1zwn20 _1psv1zeb9 _1psv1ze0']"))
				.getText();

	}
}