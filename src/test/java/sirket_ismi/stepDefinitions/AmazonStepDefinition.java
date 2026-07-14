package sirket_ismi.stepDefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.Keys;
import sirket_ismi.pages.AmazonPage;
import sirket_ismi.utilities.ConfigReader;
import sirket_ismi.utilities.Driver;

public class AmazonStepDefinition {

    AmazonPage amazonPage= new AmazonPage();


    @Given("kullanıcı amazon sayfasına gider")
    public void kullanıcıAmazonSayfasınaGider() {

        Driver.getDriver().get(ConfigReader.getProperty("amazonUrl"));
    }

    @When("arama kutusunda samsung aratılır")
    public void aramaKutusundaSamsungAratılır() {

        amazonPage.aramaKutusu.sendKeys("samsung", Keys.ENTER);

    }



    @When("arama kutusunda iphone aratılır")
    public void aramaKutusundaIphoneAratılır() {
            amazonPage.aramaKutusu.sendKeys("iphone", Keys.ENTER);}


    @And("sayfayı kapatır")
    public void sayfayı_kapatır() {

        Driver.closeDriver();
    }

    @Given("kullanıcı {string} sayfasına gider")
    public void kullanıcıSayfasınaGider(String url) {
        Driver.getDriver().get(url);

    }

    @When("arama kutusunda {string} aratılır")
    public void aramaKutusundaAratılır(String str) {
        amazonPage.aramaKutusu.sendKeys(str);

    }
}


