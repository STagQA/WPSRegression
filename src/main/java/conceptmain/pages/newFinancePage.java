package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class newFinancePage extends Utilities {
    public newFinancePage() {
        PageFactory.initElements(driver, this);

    }
    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSFinancialsEditor_ctl00_FlexNumericTextBoxStockCostActual_NumericTextBox")
    WebElement actualStockTab;

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSFinancialsEditor_ctl00_FlexNumericTextBoxActualPlant_NumericTextBox")
    WebElement miscCosts;
    public void fillActualStock(String number){
        actualStockTab.clear();
        actualStockTab.sendKeys(number);
    }
    public boolean checkActualTabsStatus(){
        List<WebElement> tabs = Arrays.asList(actualStockTab,actualLabour,miscCosts);
        List<String> tabNames=Arrays.asList("Actual stock","Actual Labour","Misc cost");
        System.out.println(actualStockTab.isEnabled());
        for(int i=0;i< tabs.size();i++){
            if(tabs.get(i).isEnabled()){
                log.info(tabNames.get(i)+" is still Enable and can be edited");
                return false;
            }
        }
        return true;
    }
    public boolean checkActualTabValuesAs(String stock,String labour,String MiscCost){
        List<WebElement> tabs = Arrays.asList(actualStockTab,actualLabour,miscCosts);
        List<String> tabNames=Arrays.asList("Actual stock","Actual Labour","Misc cost");
        List<String> values =Arrays.asList(stock,labour,MiscCost);
        JavascriptExecutor js=(JavascriptExecutor) driver;
        boolean allmatch=false;
        for(int i =0;i< tabs.size();i++){
            String value=(String)js.executeScript("return arguments[0].value", tabs.get(i));
            log.info(tabNames.get(i) + " has value as " + value );

            if (value.equals(values.get(i))) {
                allmatch=true;
            }else {
                log.info(tabNames.get(i) + " does not have 0.00 value");
            }
        }
        return allmatch;
    }

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSFinancialsEditor_ctl00_FlexTimeSpanTimeTaken_textBoxHours")
    WebElement actualHoursTab;

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSFinancialsEditor_ctl00_FlexTimeSpanTimeTaken_TextBox")
    WebElement actualMinutesTab;

    public void fillActualTIme(String time,String minutes){
        actualHoursTab.clear();
        actualHoursTab.sendKeys(time);
        actualMinutesTab.clear();
        actualMinutesTab.sendKeys(minutes);
    }

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSFinancialsEditor_ctl00_FlexNumericTextBoxLabourCostActual_NumericTextBox")
    WebElement actualLabour;
    public void fillActualLabour(String num){
        actualLabour.clear();
        actualLabour.sendKeys(num);
    }

    @FindBy(id="ctl00_ctl00_ToolbarEx_Save")
    WebElement saveButton;
    public void clickOnFinanceSaveButton(){
        saveButton.click();
    }

    public boolean isFinancePagePopUpAppear(){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(3));
        try {
            WebElement financePagePopUp = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("ctl00_ctl00_ctl33_contentPanel")));
            log.info("finance page Pop up appears");
            return financePagePopUp.isDisplayed();
        }catch(TimeoutException e){
            return false;
        }
    }

    public void acceptFinancePagePopUp(){
        WebElement okButton = driver.findElement(By.id("ctl00_ctl00_ctl33_ctl01"));
        okButton.click();
    }
}
