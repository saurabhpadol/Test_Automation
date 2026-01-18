package TestCase;

import static org.testng.Assert.fail;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.crm.BaseClass.HomePageBase;

@Listeners(com.crm.Listeners.WithScreenshot.class)

public class Home extends HomePageBase {
	@Test
	public void tc_0008() throws InterruptedException 
	{
		Thread.sleep(5000);
	Reporter.log("Iam tc_008",true);
	fail();
  }
}
