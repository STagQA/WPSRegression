package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DocumentsPage extends Utilities {
    public DocumentsPage() {
        PageFactory.initElements(driver, this);

    }

    @FindBy(id= "ctl00_ctl00_ToolbarEx_New")
    WebElement newDocPlusSign;

    public void clickOnNewDocPlusSign(){
        newDocPlusSign.click();
    }

}
