package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LognotesPage extends Utilities {
    public LognotesPage() {
        PageFactory.initElements(driver, this);

    }

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteLoC_comboBox_Input")
    WebElement WOStatusTab;
    public String fetch_WO_Status(){
        return WOStatusTab.getDomAttribute("value");
    }

    @FindBy(id="ctl00_ctl00_ToolbarEx_New")
    WebElement logNotePlusSignButton;
    public void clickOnLogNOtePlusSignButton(){
        logNotePlusSignButton.click();
    }

    @FindBy(id="ctl00_ctl00_detailHeaderPlaceHolder_labelPageAdditionalInfo")
    WebElement toprightStatusTab;
    public String fetchTopRIghtStatusTabInfo(){
       return fetchText(toprightStatusTab);
    }

     public void clickOnDesiredLogNote(String string){
      By lognote=By.xpath("//td[text()='"+string+"']");
      WebElement element=driver.findElement(lognote);
      doubleClick(element);
    }
    public boolean isLogNoteDisplayed(String string){
        By lognoteLocator=By.xpath("//td[text()='"+string+"']");
        try{
            WebElement lognote=new WebDriverWait(driver,Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(lognoteLocator));
            return lognote.isDisplayed();
        }catch (TimeoutException e){
            return false;
        }
    }
    By commentSectionLogNote=By.id("ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_EventsEditor_ctl00_TextBoxEV_COMMENTS");
    public String fetchTextFromLogNoteCommentSection(){
        waitpageload(3);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement textarea = wait.until(ExpectedConditions.visibilityOfElementLocated(commentSectionLogNote));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String content = (String) js.executeScript("return arguments[0].textContent;", textarea);
        return content;
    }

    public void labourAndMaterialCostChange(String string){
        Pattern labourIncrease = Pattern.compile("Labour Costs updated from 0 to (\\d+)");
        Pattern materialIncrease = Pattern.compile("Material costs updated from 0 to (\\d+)");

        Pattern labourReset = Pattern.compile("Labour Costs updated from (\\d+) to 0");
        Pattern materialReset = Pattern.compile("Material costs updated from (\\d+) to 0");

        boolean isLabourIncreased=false;
        boolean isMaterialIncreased=false;
        boolean isLabourReset=false;
        boolean isMaterialReset=false;

       Matcher labourIncMatcher=labourIncrease.matcher(string);
       if(labourIncMatcher.find() && Integer.parseInt(labourIncMatcher.group(1))>0){
           isLabourIncreased=true;
       }
        Matcher materialIncMatcher = materialIncrease.matcher(string);
        if (materialIncMatcher.find() && Integer.parseInt(materialIncMatcher.group(1)) > 0) {
            isMaterialIncreased = true;
        }
        Matcher labourResetMatcher = labourReset.matcher(string);
        if (labourResetMatcher.find() && Integer.parseInt(labourResetMatcher.group(1)) > 0) {
            isLabourReset = true;
        }

        Matcher materialResetMatcher = materialReset.matcher(string);
        if (materialResetMatcher.find() && Integer.parseInt(materialResetMatcher.group(1)) > 0) {
            isMaterialReset = true;
        }
        // Logging based on conditions
        if (isLabourIncreased && isMaterialIncreased) {
            log.info("Labour and Material costs have been increased from 0.");
        }

        if (isLabourReset && isMaterialReset) {
            log.info("Labour and Material costs have been reset to 0.");
        }

        if (!(isLabourIncreased && isMaterialIncreased) && !(isLabourReset && isMaterialReset)) {
            log.info("No valid cost changes detected (neither increase nor reset).");
        }
    }

    @FindBy(xpath = "//*[@id='ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSEditor_ctl00_fsiGridEvents_innerGrid_ctl00__0']/td[2]")
    WebElement latestWOCostUpdate;
    @FindBy(xpath = "//*[@id='ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSEditor_ctl00_fsiGridEvents_innerGrid_ctl00__1']/td[2]")
    WebElement firstWOCOstUpdate;
   public void clickOnFirstCostUpdateLognote(){
       doubleClick(firstWOCOstUpdate);
   }
    public void clickOnLatestCostUpdateLognote(){
      doubleClick(latestWOCostUpdate);
    }

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_EventsEditor_ctl00_ntxtFinancialValue_NumericTextBox")
    WebElement financeValueLognoteTab;

   public void clickAndSendValueInFinancialValue(String string){
       financeValueLognoteTab.click();
       financeValueLognoteTab.clear();
       financeValueLognoteTab.sendKeys(string);
   }
   @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_EventsEditor_ctl00_TextBoxEV_COMMENTS")
   WebElement commentBox;

   public void addComment(String string){
       commentBox.sendKeys(string);
   }

}
