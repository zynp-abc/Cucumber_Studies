
package sirket_ismi.stepDefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.But;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.devtools.v120.log.Log;
import sirket_ismi.pages.GooglePage;
import sirket_ismi.utilities.Driver;

import java.security.Key;
import java.util.List;

public class GoogleStepDefinition {

    GooglePage googlePage = new GooglePage();

    @When("google arama kutusunda {string} aratılır")
    public void googleAramaKutusundaAratılır(String arg0) {

        googlePage.aramaKutusu.sendKeys(arg0, Keys.ENTER);

    }

    @When("kullanıcı verilen bilgilerle arama yapar")
    public void kullanıcıVerilenBilgilerleAramaYapar(DataTable data)  {

        List<String> dataTableList= data.asList();

        for (int i = 0; i < dataTableList.size(); i++) {
            googlePage.aramaKutusu.sendKeys(dataTableList.get(i),Keys.ENTER);
            try {
                Thread.sleep(5000);

            } catch (Exception e) {
                throw new RuntimeException(e);
            }

            Assert.assertTrue(Driver.getDriver().getTitle().contains(dataTableList.get(i)));

            googlePage.aramaKutusu.clear();


        }

    }

    // ikinci yol

    @When("kullanıcı verilen bilgilerle arama yapar \\(ikinci yol)")
    public void kullanıcıVerilenBilgilerleAramaYaparIkinciYol(List<String> list) {

        for (String w: list){

            googlePage.aramaKutusu.sendKeys(w,Keys.ENTER);
            try {
                Thread.sleep(5000);

            } catch (Exception e) {
                throw new RuntimeException(e);
            }

            Assert.assertTrue(Driver.getDriver().getTitle().contains(w));
            googlePage.aramaKutusu.clear();

        }




    }

    @Then("sayfa başlığının {string} içerdiğini test eder")
    public void sayfaBaşlığınınIçerdiğiniTestEder(String expected) {


        String actual = Driver.getDriver().getTitle();
        Assert.assertTrue(expected+actual,actual.contains(expected));





    }

    @But("kullanıcı {int} saniye bekler")
    public void kullanıcıSaniyeBekler(int arg0) {



        try {
            Thread.sleep(5000);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }



   /* @Then("sayfa başlığının {string} içerdiğini test eder")
    public void sayfaBaşlığınınIçerdiğiniTestEder(String expectedWord) {
        String actualTitle = Driver.getDriver().getTitle();
        System.out.println("Sayfa başlığı = " + actualTitle);

        // Büyük/küçük harf fark etmeden kontrol et
        Assert.assertTrue(actualTitle.toLowerCase().contains(expectedWord.toLowerCase()));
    }


  /* @Then("sayfa başlığının {string} içerdiğini test eder")
    public void sayfaBaşlığınınIçerdiğiniTestEder(String arg0) {

        Assert.assertTrue(Driver.getDriver().getTitle().contains(arg0));

    }*/
}

