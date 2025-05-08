package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AssociateWorkOrdersPage extends Utilities {
    public AssociateWorkOrdersPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSEditor_ctl00_fsiGridTaskWorkOrders_innerGrid_ctl00__0")
    WebElement linkedWO;
    public boolean verifyWOIsVisible(){
       return linkedWO.isDisplayed();
    }
    public void clickOnAssocitedWO(){
        linkedWO.click();
    }

    @FindBy(id="ctl00_ctl00_ToolbarEx_Edit")
    WebElement associatedWOEditButton;
    public void clickonAssociatedWoEditButton(){
        associatedWOEditButton.click();
    }

    @FindBy(id="ctl00_ctl00_ToolbarEx_AssociateNewWorkOrdersKey")
    WebElement linkNewWorkOrderButton;
    public void clickOnLinkNewWorkOrderButton(){
        linkNewWorkOrderButton.click();
    }

}
