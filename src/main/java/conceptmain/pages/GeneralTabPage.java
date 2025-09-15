package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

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
       /* sendFirstTwoChar(WOStatusTab,status);*/
        By showMoreTab=By.id("ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteLoC_comboBox_MoreResultsBox");
        By option=By.xpath("//*[text()='"+status+"']");
        typeFirstTwoCharsAndBeginDropdownSearch(WOStatusTab,status,option,showMoreTab);  //new
        selectByClickingShowMore(option,showMoreTab);
    }

    @FindBy(xpath = "//*[@id='ctl00_ctl00_ToolbarEx']/div[1]/div[9]/div/div/div[1]/a/span")
    WebElement markWoAsCompleteButton;
    public void clickOnMarkWOAsCompleteButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        markWoAsCompleteButton.click();
        /* ((JavascriptExecutor) driver).executeScript("arguments[0].click()",markWoAsCompleteButton);*/
        try {
            WebElement validationMessageOkButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ctl00_ctl00_ctl47_ctl01")));
            if (validationMessageOkButton.isDisplayed()) {
                validationMessageOkButton.click();

            }
        } catch (TimeoutException e) {
            System.out.println("validation did not appear");
        }
    }

    public boolean popUpMessageAppear(){
        boolean messageAppear=false;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        try {
            WebElement validationMessageOkButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ctl00_ctl00_ctl47_ctl01")));
            if (validationMessageOkButton.isDisplayed()) {
                validationMessageOkButton.click();
               return true;
            }
        } catch (TimeoutException e) {
            System.out.println("validation did not appear");
        }
        return false;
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

    By assignresourceTab=By.xpath("//*[text()='Assign Resource']");
    public void clickOnAssignResourcesTab(){
        waitTillElementCLickableByAndClick(assignresourceTab);
    }

    By faultCode=By.id("ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSEditor_ctl00_autoCompleteFaultCode_comboBox_Input");

    public void selectfaultCode(String string){
        By option=By.xpath("//*[text()='"+string+"']");
        By showMoreTab= By.id("ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSEditor_ctl00_autoCompleteFaultCode_comboBox_MoreResultsBox");
        WebElement element= driver.findElement(faultCode);
        typeFirstTwoCharsAndBeginDropdownSearch(element,string,option,showMoreTab);
        selectByClickingShowMore(option,showMoreTab);

    }

    By faultCodeLocator= By.id("ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSEditor_ctl00_autoCompleteFaultCode_comboBox_Input");
    public void clickOnFaultCodeAndSetCorrectOption(String faultcodeopionstring){
        WebElement faultCode = driver.findElement(faultCodeLocator);
        faultCode.click();
        faultCode.clear();
        By correctOption= By.xpath("//*[text()='"+faultcodeopionstring+"']");
        By showMore=By.id("ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSEditor_ctl00_autoCompleteFaultCode_comboBox_MoreResultsBox");
        typeFirstTwoCharsAndBeginDropdownSearch(faultCode,faultcodeopionstring,correctOption,showMore);
        selectByClickingShowMore(correctOption,showMore);

    }


}
