package sirket_ismi.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import sirket_ismi.utilities.Driver;

public class BlueRentalPage {
    public BlueRentalPage() {

        PageFactory.initElements(Driver.getDriver(),this);
    }

    @FindBy(xpath = "(//a[@role='button'])[1]")
    public WebElement login;

    @FindBy(css = "#formBasicEmail")
    public WebElement email;

    @FindBy(css = "#formBasicPassword")
    public WebElement passWord;





}
