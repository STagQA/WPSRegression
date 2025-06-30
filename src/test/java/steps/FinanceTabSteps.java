package steps;

import conceptmain.pages.*;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FinanceTabSteps {

    public static final Logger log;
    MainPage mp = new MainPage();
    Utilities ut = new Utilities();
    WOManagementPage wom = new WOManagementPage();
    LognotesPage lp = new LognotesPage();
    newLognotesPage nlp = new newLognotesPage();
    GeneralTabPage gp = new GeneralTabPage();
    DocumentsPage dp = new DocumentsPage();
    newDocumentsPage ndp = new newDocumentsPage();
    newFinancePage nfp= new newFinancePage();

    static {
        log = LogManager.getLogger(FinanceTabSteps.class);
    }

    @And("User click on Financials Tab")
    public void userClickOnFinancialsTab() {
        wom.clickOnFInancialsTab();
    }

    private String actualStock;
    private String actualLabour;
    @And("User fills Actual Stock as {string} and Actual labour as {string}")
    public void userFillsActualStockAsAndActualLabourAs(String stock, String labour) {
        this.actualStock=stock;
        this.actualLabour=labour;
        nfp.fillActualStock(stock);
        nfp.fillActualLabour(labour);
    }

    @And("User Click on Financial Save Button")
    public void userClickOnFinancialSaveButton() {
        nfp.clickOnFinanceSaveButton();
        if(nfp.isFinancePagePopUpAppear()){
            nfp.acceptFinancePagePopUp();
            wom.clickOnGeneralTab();
            wom.clickonlogNotesTab();
            wom.clickOnFInancialsTab();
            nfp.fillActualStock(actualStock);
            nfp.fillActualLabour(actualLabour);
            nfp.fillActualTIme(actualHours,actualMinutes);
        }

    }
    private String actualHours;
    private String actualMinutes;
    @And("User fills Actual time as {string} hours and {string} minutes")
    public void userFillsActualTimeAsHoursAndMinutes(String hours, String minutes) {
        this.actualHours=hours;
        this.actualMinutes=minutes;
        nfp.fillActualTIme(hours,minutes);
    }

    @Then("User check in Financial Tab actual values is editable or not")
    public void userCheckInFinancialTabActualValuesIsEditableOrNot() {
       if(nfp.checkStockAndLabourTabStatus()){
           log.info("Everything is locked in finance Tab");
       }else {
           log.info("Actual cost is still editable");
       }

    }

}
