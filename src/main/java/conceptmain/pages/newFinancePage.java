package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class newFinancePage extends Utilities {
    public newFinancePage() {
        PageFactory.initElements(driver, this);

    }
    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSFinancialsEditor_ctl00_FlexNumericTextBoxStockCostActual_NumericTextBox")
    WebElement actualStockTab;

    public void fillActualStock(String number){
        actualStockTab.clear();
        actualStockTab.sendKeys(number);
    }

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSFinancialsEditor_ctl00_FlexTimeSpanTimeTaken_textBoxHours")
    WebElement actualHoursTab;

    public void fillActualTIme(String time,String minutes){
        actualHoursTab.clear();
        actualHoursTab.sendKeys(time);
        actualMinutesTab.clear();
        actualMinutesTab.sendKeys(minutes);
    }
    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSFinancialsEditor_ctl00_FlexTimeSpanTimeTaken_TextBox")
    WebElement actualMinutesTab;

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
}
