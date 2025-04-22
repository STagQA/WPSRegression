package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPage extends Utilities {
    public MainPage(){
        PageFactory.initElements(driver,this);
    }

    @CacheLookup
    @FindBy(id = "ctl00_FsiNavigator1_title")
    private WebElement favouritePageTab;


    public String favouritePageTabText(){
        return fetchText(favouritePageTab);
    }
}
