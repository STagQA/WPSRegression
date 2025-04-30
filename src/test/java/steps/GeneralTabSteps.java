package steps;

import conceptmain.pages.*;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GeneralTabSteps {
    public static final Logger log;
    MainPage mp=new MainPage();
    Utilities ut=new Utilities();
    WOManagementPage wom=new WOManagementPage();
    LognotesPage lp=new LognotesPage();
    newLognotesPage nlp = new newLognotesPage();
    GeneralTabPage gp=new GeneralTabPage();

    static {
        log = LogManager.getLogger(GeneralTabSteps.class);
    }
    @And("User click on GeneralTab")
    public void userClickOnGeneralTab() throws InterruptedException {
        Thread.sleep(5000);
        ut.getallWindoeNames();
        wom.clickOnGeneralTab();



    }

    @And("User click on WO Status tab and clear it")
    public void userClickOnWOStatusTabAndClearIt() throws InterruptedException {
        Thread.sleep(500);
        gp.clearWOStatusTab();
        gp.clickWOStatusTab();

    }

    @And("User select option as {string}")
    public void userSelectOptionAs(String status) throws InterruptedException {
       gp.setWoStatus(status);

    }

    @Then("Click On Mark Work Order As Complete")
    public void clickOnMarkWorkOrderAsComplete() throws InterruptedException {
        Thread.sleep(5000);
        gp.clickOnMarkWOAsCompleteButton();
        System.out.println("wo status completed");
    }

    @And("Verify status as {string}")
    public void verifyStatusAs(String status) {
        String actual=gp.fetchWOStatus();
        System.out.println(actual);
    }

    @And("User click on save button of General tab")
    public void userClickOnSaveButtonOfGeneralTab() throws InterruptedException {
        Thread.sleep(500);
        gp.clickOnSaveButton();
    }

    @And("User click on AssignTab")
    public void userClickOnAssignTab() {
        gp.clickOnAssignTab();

    }

    @And("User click on Assign Resource Tab")
    public void userClickOnAssignResourceTab() throws InterruptedException {
        Thread.sleep(500);
        gp.clickOnAssignResourcesTab();
        Thread.sleep(500);
        ut.getallWindoeNames();
        Thread.sleep(500);
        ut.switchDriverToNewWindow("\n" +
                "\tNew Entity");
    }
}
