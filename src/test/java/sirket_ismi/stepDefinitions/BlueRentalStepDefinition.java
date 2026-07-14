package sirket_ismi.stepDefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.Keys;
import sirket_ismi.pages.BlueRentalPage;
import sirket_ismi.utilities.ConfigReader;
import sirket_ismi.utilities.Driver;

public class BlueRentalStepDefinition {

    BlueRentalPage blueRentalPage= new BlueRentalPage();

    @Given("kullanıcı blueRentalCar sayfasına gider")
    public void kullanıcıBlueRentalCarSayfasınaGider() {

        Driver.getDriver().get(ConfigReader.getProperty("blueRentalUrl"));

    }
    @When("login butonuna tıklar")
    public void loginButonunaTıklar() {

        blueRentalPage.login.click();

    }


    @And("email ve password ile login olur")
    public void emailVePasswordIleLoginOlur() {


        blueRentalPage.email.sendKeys(ConfigReader.getProperty("blueRentalEmail"));
        blueRentalPage.passWord.sendKeys(ConfigReader.getProperty("blueRentalPassword"),Keys.ENTER);


    }


    @And("kullanıcı {string} ve {string} bilgilerini girer")
    public void kullanıcıVeBilgileriniGirer(String email, String password) {

        blueRentalPage.email.sendKeys(email);
        blueRentalPage.passWord.sendKeys(password);

    }

   /* @Then("login olduğunu doğrular")
    public void loginOlduğunuDoğrular() {

    }*/
}
