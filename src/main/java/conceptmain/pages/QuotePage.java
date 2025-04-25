package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.Set;

public class QuotePage extends Utilities {

    public QuotePage() {
        PageFactory.initElements(driver, this);

    }


    @FindBy(id= "ctl00_ctl00_ToolbarEx_Save")
    WebElement saveQuoteButton;


    @FindBy(id= "ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_IssuedQuoteEditor_TabContainer_TabPanel0_IssuedQuoteDetails_Editor_autoCompleteRequestedBy_comboBox_Input")
    WebElement requestByTab;

    public void clickOnsaveQuoteButton(){
        waitTillElementisVisibleorclickable(saveQuoteButton);
        saveQuoteButton.click();
    }

    /*Ravi Somayajula*/
    public void requestQuoteByname(String name) throws InterruptedException {
        requestByTab.click();
        String[] chunks=name.split(" ");
        requestByTab.sendKeys(chunks[0]);
        By requestName= By.xpath("//*[contains(text(),' "+name+"')]");
        By dropDownTab = By.id("ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_IssuedQuoteEditor_TabContainer_TabPanel0_IssuedQuoteDetails_Editor_autoCompleteRequestedBy_comboBox_MoreResultsBox");
        selectByClickingShowMore(requestName,dropDownTab);

    }

    @FindBy(id = "ctl00_ctl00_ToolbarEx_New")
    WebElement newQuotePlusSign;

    public void clicOnNewQuotePlusSign(){
        newQuotePlusSign.click();
    }

    public void getallWindowsHandles(){
        Set<String> allwindoes =driver.getWindowHandles();
        for(String cwind:allwindoes){
            System.out.println(driver.switchTo().window(cwind).getTitle());
        }
    }
    public void switchtoNewQuoteGenerationPage(){
       switchDriverToNewWindow("New Entity");
    }


    @FindBy(id="ctl00_ctl00_ToolbarEx_IssueQuote")
    WebElement issueQuoteButton;

    public void clickOnIssueQuoteButton(){
        issueQuoteButton.click();
    }


    @FindBy(id= "ctl00_ctl00_ctl34_ctl01")
    WebElement validationMessageOkButton;

    public void clickOnValidationOkButton(){
        validationMessageOkButton.click();
        System.out.println("validation works fine");
    }

    /*@CacheLookup
    @FindBy(xpath = "//*[@id='ctl00_ctl00_ToolbarEx']/div/div[1]/div/div/div[1]/a/span")
    WebElement saveButtonAfterQuoteCreation;
    public void clickonSaveAfterCreatingQuote(){
       clickUsingAction(saveButtonAfterQuoteCreation);
    }*/


   /* @FindBy(xpath = "//*[text()='Issue']")
    WebElement issueQuoteBUtton;

    public void clickonIssueQuoteButton(){
        issueQuoteBUtton.click();
    }*/


    @FindBy(xpath = "//*[text()='Approve']")
    WebElement approvebutton;

    public void clickOnApproveButton(){
        approvebutton.click();
    }

    @FindBy(id = "ctl00_ctl00_ToolbarEx_New")
    WebElement quotePlussignButton;

    public void clickonquotePagePlusSignButton(){
        quotePlussignButton.click();
        waitpageload(2);

    }


}
