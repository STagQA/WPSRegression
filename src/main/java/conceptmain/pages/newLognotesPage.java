package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class newLognotesPage extends Utilities {

    public newLognotesPage() {
        PageFactory.initElements(driver, this);

    }



    @FindBy(id= "ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_EventsEditor_ctl00_DropDownListEV_EVENT_comboBox_Input")
    WebElement logNoteDetailsLogNoteTab;
    //this one has come down from feature file
    public void selectLognoteTypeFromDropDown(String string) throws InterruptedException {
        logNoteDetailsLogNoteTab.click();
        By showmore= By.id("ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_EventsEditor_ctl00_DropDownListEV_EVENT_comboBox_MoreResultsBox");
        By option = By.xpath("//li[text()='"+string+"']");
        typeFirstTwoCharsAndBeginDropdownSearch(logNoteDetailsLogNoteTab,string,option,showmore);     //new implemented
        selectByClickingShowMore(option,showmore);
    }

    @FindBy(id= "ctl00_ctl00_ToolbarEx_SaveAndClose")
    WebElement saveAndCloseButton;
    public void clickOnSaveAndCloseButtonOfLogNotes(){
        saveAndCloseButton.click();
    }

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_EventsEditor_ctl00_TextBoxEV_COMMENTS")
    WebElement commentBox;
    public void clickAndClearCommentBox(){
        commentBox.click();
        commentBox.clear();
    }
    public void commentOnLogNoteTab(String string){
        commentBox.sendKeys(string);
    }

    By missingComment = By.cssSelector("#ctl00_ctl00_ctl33_contentPanel");
    By missingCommentOkButton = By.cssSelector("#ctl00_ctl00_ctl33_ctl01");
    public boolean missingTextValidationMessage(){
        try {
             if(isDisplayedquick(missingComment)){
                 WebElement okButton = driver.findElement(missingCommentOkButton);
                 clickUsingAction(okButton);
                 return true;
                 }
            } catch (TimeoutException | NoSuchElementException e) {
            e.printStackTrace();
        }
        return false;
    }
}
