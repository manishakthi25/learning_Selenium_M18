package testScripts;
import org. openqa. selenium. By;
import org. openqa. selenium. WebElement;
import org. testng. Assert;
import org. testng. Reporter;
import org. testng. annotations. Test;

import generic_Utilities.BaseTest;
import generic_Utilities.WebDriver_Utility;

		public class CartTest extends BaseTest {
		@Test(priority = 1)
	public void addToCartTest() {
		WebElement addToCart = driver. findElement(By. xpath("//a[text( )='14.1-inchLaptop']/ancestor ::div[@class='details' ]/descendant :: input"));
		WebDriver_Utility.scrollToElement(driver, addToCart);
		addToCart.click();
		driver.findElement(By.partialLinkText("Shopping")).click();
		Assert.assertEquals(driver.getTitle().contains("Wishlist"), true);
		WebDriver_Utility. takesScreenshot(driver);
		}
		@Test(priority = 2)
		public void updateProductCountTest() {
		Reporter. log("\t\tUpdate Cart", true);
		driver.findElement(By.partialLinkText( "Shopping") ). click( );
		WebElement quantity = driver. findElement(By.xpath("//input[ contains(@name,'itemquantity') ]"));
		quantity.clear();
		quantity. sendKeys("5");
		driver.findElement(By. name("updatecart" ) ).click();
		Assert.assertEquals(driver.getTitle().contains("Wishlist"), true);
		WebDriver_Utility. takesScreenshot(driver);
		}
		@Test(priority = 3)
		public void removeFromCartTest() {
		Reporter. log("\t\tRemove From Cart", true);
		driver.findElement(By.partialLinkText("Shopping")).click();
		driver. findElement(By. name( "removefromcart" ) ).click();
		driver. findElement(By. name( "updatecart" ) ).click();
		Assert.assertEquals(driver.getTitle().contains("Shopping"), true);
		WebDriver_Utility. takesScreenshot(driver);
	}
		}
		
		
	
		
			/*@Test (priority = 1) 
			public void addToCartTest() throws IOException {
				
				
				Reporter.log("\t\tAdd To Cart", true);
				WebElement addToCart = driver.findElement(By.xpath("//a[contains(text(),'14.1-inch')]/ancestor::div[@class='details']//input"));
					
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].scrollIntoView(false)", addToCart);
				addToCart.click();
				driver.findElement(By.partialLinkText("Shopping")).click();
				
				TakesScreenshot ts = (TakesScreenshot) driver;
				File src = ts.getScreenshotAs(OutputType.FILE);
				File dest = new File("./src/test/resources/Screenshot/addToCartTest.png");
				FileHandler.copy(src, dest);
				
			}
			
			@Test(priority = 2) 
			public void updateProductCountTest() throws IOException {
				
				Reporter.log("\t\tUpdate Cart", true);	
				driver.findElement(By.partialLinkText("Shopping")).click();
				WebElement quantity = driver.findElement(By.xpath("//input[contains(@name, 'itemquantity')]"));
				quantity.clear();
				quantity.sendKeys("5");
				driver.findElement(By.name("updatecart")).click();
				
				
				TakesScreenshot ts = (TakesScreenshot) driver;
				File src = ts.getScreenshotAs(OutputType.FILE);
				File dest = new File("./src/test/resources/Screenshot/updateProductCountTest.png");
				FileHandler.copy(src, dest);
									
			}

		@Test(priority = 3) 
		public void removeFromCartTest() throws IOException {
			
			Reporter.log("\t\tRemove from Cart", true);
			driver.findElement(By.partialLinkText("Shopping")).click();
			driver.findElement(By.name("removefromcart")).click();
			driver.findElement(By.name("updatecart")).click();
			
			TakesScreenshot ts = (TakesScreenshot) driver;
			File src = ts.getScreenshotAs(OutputType.FILE);
			File dest = new File("./src/test/resources/Screenshot/updateProductCountTest.png");
			FileHandler.copy(src, dest);
			
		}
	}
	*/
					
		
		/*@Test (priority = 1) 
		public void addToCartTest() throws IOException {
			
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get("https://demowebshop.tricentis.com/");
			driver.findElement(By.linkText("Log in")).click();
			driver.findElement(By.id("Email")).sendKeys("mani250608@gmail.com");
			driver.findElement(By.id("Password")).sendKeys("Mani@123");
			driver.findElement(By.xpath("//input[@value='Log in']")).click();
			
			WebElement addToCart = driver.findElement(By.xpath("//a[contains(text(),'14.1-inch')]/ancestor::div[@class='details']//input"));
				
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(false)", addToCart);
			addToCart.click();
			driver.findElement(By.partialLinkText("Shopping")).click();
			
			TakesScreenshot ts = (TakesScreenshot) driver;
			File src = ts.getScreenshotAs(OutputType.FILE);
			File dest = new File("./src/test/resources/Screenshot/addToCartTest.png");
			FileHandler.copy(src, dest);
			
			driver.findElement(By.linkText("Log out")).click();
			driver.quit();		
			
		}
		
		@Test(priority = 2) 
		public void updateProductCountTest() throws IOException {
			
			WebDriver driver = new ChromeDriver ();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get("https://demowebshop.tricentis.com/");
			driver.findElement(By.linkText("Log in")).click();
			driver.findElement(By.id("Email")).sendKeys("mani250608@gmail.com");
			driver.findElement(By.id("Password")).sendKeys("Mani@123");
			driver.findElement(By.xpath("//input[@value = 'Log in']")).click();
			
			driver.findElement(By.partialLinkText("Shopping")).click();
			WebElement quantity = driver.findElement(By.xpath("//input[contains(@name, 'itemquantity')]"));
			quantity.clear();
			quantity.sendKeys("5");
			driver.findElement(By.name("updatecart")).click();
			
			
			TakesScreenshot ts = (TakesScreenshot) driver;
			File src = ts.getScreenshotAs(OutputType.FILE);
			File dest = new File("./src/test/resources/Screenshot/updateProductCountTest.png");
			FileHandler.copy(src, dest);
			
			driver.findElement(By.linkText("Log out")).click();
			driver.quit();		
			
		}

	@Test(priority = 3) 
	public void removeFromCartTest() throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("mani250608@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Mani@123");
		driver.findElement(By.xpath("//input[@value = 'Log in']")).click();
		driver.findElement(By.partialLinkText("Shopping")).click();
		driver.findElement(By.name("removefromcart")).click();
		driver.findElement(By.name("updatecart")).click();
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./src/test/resources/Screenshot/updateProductCountTest.png");
		FileHandler.copy(src, dest);
		
		driver.findElement(By.linkText("Log out")).click();
		driver.quit();
	
	*/


