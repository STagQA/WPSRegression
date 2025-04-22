package conceptmain.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import conceptmain.propertyreader.PropertyReader;
import conceptmain.utilities.Utilities;

public class SigninPage extends Utilities {

    public SigninPage(){
        PageFactory.initElements(driver,this);
    }
    private final String id= PropertyReader.getInstance().getProperty("Conceptid");
    private final String password = PropertyReader.getInstance().getProperty("password");


    @CacheLookup
    @FindBy(id = "ctl00_contentPlaceHolder_loginControl_UserName")
    private WebElement idTab;

    @CacheLookup
    @FindBy(id="ctl00_contentPlaceHolder_loginControl_Password")
    private WebElement pass;

    @CacheLookup
    @FindBy(id="ctl00_contentPlaceHolder_loginControl_LoginButton")
    public WebElement signinButton;


    public void enterID(){
        idTab.sendKeys("Shubham Panchal");
    }

    public void enter_password(){
        pass.sendKeys(password);

    }

    public void clickonSignInButton(){
        clickonElementsimple(signinButton);
    }

}
