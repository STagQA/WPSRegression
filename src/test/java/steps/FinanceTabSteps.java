package steps;

import conceptmain.pages.*;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static conceptmain.driverfactory.ManageDriver.driver;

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
        ut.waitTillProcessingIsGone();
    }

    @And("User Click on Financial Save Button")
    public void userClickOnFinancialSaveButton() {
        nfp.clickOnFinanceSaveButton();
        ut.waitTillProcessingIsGone();
        boolean result= ut.acceptalertIfPresent(3);
        boolean financepopupappeared = nfp.isFinancePagePopUpAppear();
        if(financepopupappeared) {
            nfp.acceptFinancePagePopUp();
        }
        if(financepopupappeared || result){
            wom.clickOnGeneralTab();
            wom.clickonlogNotesTab();
            wom.clickOnFInancialsTab();
            nfp.fillActualStock(actualStock);
            nfp.fillActualLabour(actualLabour);
            nfp.fillActualTIme(actualHours,actualMinutes);
            nfp.clickOnFinanceSaveButton();
            ut.waitTillProcessingIsGone();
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
    public void userCheckInFinancialTabActualValuesIsEditableOrNot() throws InterruptedException {
        Thread.sleep(500);
       if(nfp.checkActualTabsStatus()){
           log.info("Everything is locked in finance Tab");
       }else {
           log.info("Actual Tab element is still editable");
       }

    }

    @And("User verify the value of actualtab values as Actual stock {string} Actual labour {string} and Misc cost {string}")
    public void userVerifyTheValueOfActualtabValuesAsActualStockActualLabourAndMiscCost(String stock, String labour, String MiscCost) {
        boolean result=nfp.checkActualTabValuesAs(stock,labour,MiscCost);
        if(result){
            log.info("Actual cost tabs values matched");
        }else{
            log.error("Actual cost values does not matched");
        }

    }
}
