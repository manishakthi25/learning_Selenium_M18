package learning_Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Click_And_SendKeys_Method {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        Thread.sleep(2000);

        WebElement textField = driver.findElement(By.name("q"));
        WebElement button = driver.findElement(By.xpath("//input[@value='Search']"));

        Actions action = new Actions(driver);
        action.sendKeys(textField, "laptop").perform();
        action.click(button).perform();
    }
}