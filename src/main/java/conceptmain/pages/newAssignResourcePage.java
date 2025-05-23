package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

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
        By option= By.xpath("//li[text()='"+string+"']");
        By showmore=By.id("ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASK_TIMEEditor_TabContainer_TabPanel0_F_TASK_TIMEAssignment_Editor_FsiAutoCompleteTT_NAME_comboBox_MoreResultsBox");
        selectByClickingShowMore(option,showmore);
    }

    public void selectResourceConfirmation(String string){
        // Confirm selection is finalized
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        String clientStateId = "ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASK_TIMEEditor_TabContainer_TabPanel0_F_TASK_TIMEAssignment_Editor_FsiAutoCompleteTT_NAME_comboBox_ClientState";

// Step 1: Wait until expected text appears in ClientState
        wait.until(driver1 -> {
            String json = driver1.findElement(By.id(clientStateId)).getAttribute("value");
            return json.contains("\"text\":\"" + string + "\"");
        });
        System.out.println("Resource confirmation done");
// Step 2: Optional short delay to stabilize
      /*  Thread.sleep(300);*/  // Add only if absolutely needed

    }

    @FindBy(id="ctl00_ctl00_ToolbarEx_SaveAndClose")
    WebElement saveAndCloseButton;
    public void clickOnSaveAndCloseButtonOfResourcesTab(){
        saveAndCloseButton.click();
    }
}
