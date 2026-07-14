package sirket_ismi.stepDefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.Keys;
import sirket_ismi.pages.DataTablePage;

public class DataTableStepDefinition {

    DataTablePage dataTablePage = new DataTablePage();


    @When("kullanıcı sayfadaki tabloda new butonuna basar")
    public void kullanıcıSayfadakiTablodaNewButonunaBasar() {

        dataTablePage.newButton.click();
    }

    @And("kullanıcı verilen bilgileri girer {string},{string},{string},{string}, {string},{string},{string}")
    public void kullanıcıVerilenBilgileriGirer(String arg0, String arg1, String arg2, String arg3, String arg4, String arg5, String arg6) {

        dataTablePage.firstname.sendKeys(arg0);
        dataTablePage.lastname.sendKeys(arg1);
        dataTablePage.position.sendKeys(arg2);
        dataTablePage.office.sendKeys(arg3);
        dataTablePage.extension.sendKeys(arg4);
        dataTablePage.startDate.sendKeys(arg5);
        dataTablePage.salary.sendKeys(arg6);



    }

    @And("create butonuna basar")
    public void createButonunaBasar() {
        dataTablePage.createButton.click();

    }

   /* @And("kullanıcı search bölümüne {string} bilgisini girer")
    public void kullanıcıSearchBölümüneBilgisiniGirer(String arg0) {

        dataTablePage.searchName.sendKeys(arg0);


    }

    @Then("kullanıcı {string} başarılı bir kayıt yapıldığını doğrular")
    public void kullanıcıBaşarılıBirKayıtYapıldığınıDoğrular(String arg0) {

        Assert.assertTrue(dataTablePage.firstCell.getText().contains(arg0));

    }   */
}
