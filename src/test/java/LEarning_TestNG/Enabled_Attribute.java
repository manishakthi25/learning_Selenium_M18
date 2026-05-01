package LEarning_TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled_Attribute {
	
	@Test()
	public void loginTest() {
		
		Reporter.log("Executing Login Test Case", true );
	}
	@Test(enabled = false) //Disable the test case
	
	public void registerTest() {
		Reporter.log("Executing Register Test Case", true);
	}
	
	@Test(dependsOnMethods = "loginTest") 
	public void purchaseTest() {
		Reporter.log("Executing the Purchase Test Case", true);
	}

}
