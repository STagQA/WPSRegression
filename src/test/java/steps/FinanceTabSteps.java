package steps;

import conceptmain.pages.*;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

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


    @And("User fills Actual Stock as {string} and Actual labour as {string}")
    public void userFillsActualStockAsAndActualLabourAs(String stock, String labour) {
        nfp.fillActualStock(stock);
        nfp.fillActualLabour(labour);
    }

    @And("User Click on Financial Save Button")
    public void userClickOnFinancialSaveButton() {
        nfp.clickOnFinanceSaveButton();
    }

    @And("User fills Actual time as {string} hours and {string} minutes")
    public void userFillsActualTimeAsHoursAndMinutes(String hours, String minutes) {
        nfp.fillActualTIme(hours,minutes);
    }
}
