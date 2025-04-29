package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LognotesPage extends Utilities {
    public LognotesPage() {
        PageFactory.initElements(driver, this);

    }

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteLoC_comboBox_Input")
    WebElement WOStatusTab;

    public String fetch_WO_Status(){
        return WOStatusTab.getDomAttribute("value");
    }

    @FindBy(id="ctl00_ctl00_ToolbarEx_New")
    WebElement logNotePlusSignButton;

    public void clickOnLogNOtePlusSignButton(){
        logNotePlusSignButton.click();
    }

    @FindBy(id="ctl00_ctl00_detailHeaderPlaceHolder_labelPageAdditionalInfo")
    WebElement toprightStatusTab;

    public String fetchTopRIghtStatusTabInfo(){
       return fetchText(toprightStatusTab);
    }

}
