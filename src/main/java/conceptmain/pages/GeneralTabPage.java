package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GeneralTabPage extends Utilities {
    public GeneralTabPage() {
        PageFactory.initElements(driver, this);

    }
    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteLoC_comboBox_Input")
    WebElement WOStatusTab;
    public void clearWOStatusTab(){
        WOStatusTab.clear();
    }

    public void clickWOStatusTab(){
        WOStatusTab.click();
    }


    public void setWoStatus(String status) throws InterruptedException {
        By showMoreTab=By.id("ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteLoC_comboBox_MoreResultsBox");
        By option=By.xpath("//*[text()='"+status+"']");
        selectByClickingShowMore(option,showMoreTab);
    }

    @FindBy(xpath = "//*[@id='ctl00_ctl00_ToolbarEx']/div[1]/div[9]/div/div/div[1]/a/span")
    WebElement markWoAsCompleteButton;

    public void clickOnMarkWOAsCompleteButton(){
        /*markWoAsCompleteButton.click();*/
        ((JavascriptExecutor) driver).executeScript("arguments[0].click()",markWoAsCompleteButton);
    }

    @FindBy(id= "ctl00_ctl00_detailHeaderPlaceHolder_labelPageAdditionalInfo")
    WebElement WOstatus;

    public String fetchWOStatus(){
        return fetchText(WOstatus);
    }

    @FindBy(id="ctl00_ctl00_ToolbarEx_Save")
    WebElement saveButton;

    public void clickOnSaveButton(){
        saveButton.click();
    }
    @FindBy(id="ctl00_ctl00_ToolbarEx_AssignResource")
    WebElement assignTab;

    public void clickOnAssignTab(){
        assignTab.click();
    }

    @FindBy(xpath = "//*[text()='Assign Resource']")
    WebElement assignresourceTab;

    public void clickOnAssignResourcesTab(){
      /*  waitTillElementCLickableBy();*/
        assignresourceTab.click();
    }
}
