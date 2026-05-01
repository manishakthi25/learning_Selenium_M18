package generic_Utilities;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.Status;

public class ListenersImplementation implements ITestListener {
@Override
       public void onTestFailure(ITestResult result) {
// TODO Auto-generated method stub
      ITestListener.super.onTestFailure(result);
      BaseTest.test.log(Status.FAIL, result.getName() + " is Fail");
      TakesScreenshot ts = (TakesScreenshot) BaseTest. sDriver;
      String screenshot = ts.getScreenshotAs(OutputType.BASE64);
      BaseTest.test.addScreenCaptureFromBase64String(screenshot, result.getName());
}

@Override
public void onTestSuccess(ITestResult result) {
// TODO Auto-generated method stub
      ITestListener. super.onTestSuccess(result);
      BaseTest.test.log(Status. PASS, result. getName( ) + " is Pass");
}
@Override
public void onTestSkipped(ITestResult result) {
// TODO Auto-generated method stub
     ITestListener.super.onTestSkipped(result);
     BaseTest.test. log(Status.SKIP, result.getName() + " is Skipped");
}
}