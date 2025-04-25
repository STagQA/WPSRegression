package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class newQuotePage extends Utilities {
    public newQuotePage() {
        PageFactory.initElements(driver, this);

    }


    @FindBy(id = "ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_IssueQuoteItemEditor_ctl00_textBoxEstimatedLabour_NumericTextBox")
    WebElement estimateLabourTab;


    @FindBy(id ="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_IssueQuoteItemEditor_ctl00_textBoxEstimatedMaterial_NumericTextBox")
    WebElement estimateMaterialTab;


    public void fillEstimateLabourAndMaterialTabcredentials(String labour,String material) throws InterruptedException {
        estimateMaterialTab.click();
        estimateLabourTab.sendKeys(""+labour+"");
        Thread.sleep(500);
        estimateMaterialTab.click();
        Thread.sleep(500);
        estimateMaterialTab.sendKeys(""+material+"");


    }

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_IssueQuoteItemEditor_ctl00_textBoxEstimatedTime_textBoxHours")
    WebElement estimatedTimeTab;

    public void fillEstimateTimeTab(String time){
        estimatedTimeTab.sendKeys(""+time+"");
    }

    @FindBy(id= "ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_IssueQuoteItemEditor_ctl00_textBoxEstimatedTime_TextBox")
    WebElement minuteTab;

    public void fillMinuteTab(String minutes){
        minuteTab.sendKeys(minutes);
    }



    @FindBy(id="ctl00_ctl00_ToolbarEx_SaveAndClose")
    WebElement saveAndCloseButton;

    public void clickOnSaveAndCloseButton(){
        saveAndCloseButton.click();
    }

    public void checkOnWhichPageBrowserIs(){
        System.out.println(driver.getTitle());
    }
}
