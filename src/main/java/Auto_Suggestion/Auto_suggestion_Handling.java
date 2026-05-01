package Auto_Suggestion;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto_suggestion_Handling {
	
	public static void main(String [] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.findElement(By.id("APjFqb")).sendKeys("Virat Kohli");
		Thread.sleep(2000);
		
		//Print all the Suggestions
		List<WebElement> suggestions = driver.findElements(By.xpath("//div[@class='wM6W7d']"));
		
		for (int i =0 ; i<suggestions.size(); i++) {
			
			WebElement suggestion = suggestions.get(i); 
			System.out.println(suggestion.getText());
		}
		System.out.println(suggestions.size());
		
		//Click on "virat kohli total centuries" suggestion 
		for (WebElement sug : suggestions) {
			
			if(sug.getText().equals("virat kohli total centuries")) {
				sug.click();
				break;
			}
		}
	}
}

