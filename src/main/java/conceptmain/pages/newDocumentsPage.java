package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.nio.file.Path;
import java.nio.file.Paths;

public class newDocumentsPage extends Utilities {

    public newDocumentsPage() {
        PageFactory.initElements(driver, this);

    }



    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_ConceptDocumentEditor_ctl00_TextBoxDocumentRef")
    WebElement WODetailsTab;

    public void fillWodetailsTab(String details){
        WODetailsTab.sendKeys(details);
    }

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_ConceptDocumentEditor_ctl00_autoCompleteDocumentClass_comboBox_Input")
    WebElement docClass;
    public void selectDocClass(String docclass) throws InterruptedException {
        docClass.click();
        By showmore=By.id("ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_ConceptDocumentEditor_ctl00_autoCompleteDocumentClass_comboBox_MoreResultsBox");
        By option=By.xpath("//*[contains(text(),'"+docclass+"')]");
        selectByClickingShowMore(option,showmore);

    }

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_ConceptDocumentEditor_ctl00_autoCompleteDocumentSubClass_comboBox_Input")
    WebElement docSubClass;

    public void selectDocSubClass(String subclass) throws InterruptedException {
        docSubClass.click();
        By subclassoption=By.xpath("//*[contains(text(),'"+subclass+"')]");
        By showMore= By.id("ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_ConceptDocumentEditor_ctl00_autoCompleteDocumentSubClass_comboBox_MoreResultsBox");
        selectByClickingShowMore(subclassoption,showMore);
    }

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_ConceptDocumentEditor_ctl00_DropDownEnumListRepository_comboBox_Input")
    WebElement repositoryTab;

    public void selectrepository(String contractorName) throws InterruptedException {
       /* repositoryTab.click();*/
        By option=By.xpath("//li[contains(text(),'"+contractorName+"')]");
        By showMore=By.id("ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_ConceptDocumentEditor_ctl00_DropDownEnumListRepository_comboBox_MoreResultsBox");
        typeFirstTwoCharsAndBeginDropdownSearch(repositoryTab,contractorName,option,showMore); //23/05
        selectByClickingShowMore(option,showMore);
    }

    @FindBy(css = "input[type='file']")
    WebElement browseButton;

    public void uploadDocument(){
        Path upload= Paths.get("src/test/resources/testData","doc.docx").toAbsolutePath();
        System.out.println(upload);
        browseButton.sendKeys(upload.toString());
        /*browseButton.sendKeys("C:/PERSONAL/automation upload file/doc.docx");*/
    }

    @FindBy(id="ctl00_ctl00_ToolbarEx_SaveAndClose")
    WebElement saveAndCloseButton;

    public void clickonDocumentSaveAndCloseButton(){
        saveAndCloseButton.click();
    }
}
