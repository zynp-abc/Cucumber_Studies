package sirket_ismi.hooks;


import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import sirket_ismi.utilities.Driver;

public class Hook {
    @Before
    public void setUp() throws Exception {

        System.out.println("Hook classtaki tüm scenariolardan önce çalışır");

    }

    @After
    public void tearDown(Scenario scenario) throws Exception {

     TakesScreenshot ts = (TakesScreenshot) Driver.getDriver();
     scenario.attach(ts.getScreenshotAs(OutputType.BYTES),"image/png","scenario"+scenario.getName());

     Driver.closeDriver();


    }
}
