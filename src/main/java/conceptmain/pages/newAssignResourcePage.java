package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class newAssignResourcePage extends Utilities {

    public newAssignResourcePage() {
        PageFactory.initElements(driver, this);

    }
    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASK_TIMEEditor_TabContainer_TabPanel0_F_TASK_TIMEAssignment_Editor_FsiAutoCompleteTT_NAME_comboBox_Input")
    WebElement resourceTab;

    public void clickOnResourceTab(){
      resourceTab.click();
    }
    public void selectResource(String string) throws InterruptedException {
        By option= By.xpath("//*[text()='"+string+"']");
        By showmore=By.id("ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASK_TIMEEditor_TabContainer_TabPanel0_F_TASK_TIMEAssignment_Editor_FsiAutoCompleteTT_NAME_comboBox_MoreResultsBox");
        selectByClickingShowMore(option,showmore);
    }
    @FindBy(id="ctl00_ctl00_ToolbarEx_SaveAndClose")
    WebElement saveAndCloseButton;
    public void clickOnSaveAndCloseButtonOfResourcesTab(){
        saveAndCloseButton.click();
    }
}
