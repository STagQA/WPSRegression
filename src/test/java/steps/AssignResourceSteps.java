package steps;

import conceptmain.pages.*;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AssignResourceSteps {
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
    newAssignResourcePage rp= new newAssignResourcePage();

    static {
        log = LogManager.getLogger(AssignResourceSteps.class);
    }
    String ticketWindow;
    @And("User click on AssignTab")
    public void userClickOnAssignTab() {
        ticketWindow=ut.getCurrentWindowName();
        gp.clickOnAssignTab();

    }

    @And("User click on Assign Resource Tab")
    public void userClickOnAssignResourceTab() throws InterruptedException {
      /*  Thread.sleep(500);*/
        gp.clickOnAssignResourcesTab();
     /*   Thread.sleep(500);*/
        ut.getallWindoeNames();
       /* Thread.sleep(500);*/
        ut.waitTillNumberOfWindowsAppear(3);
        ut.switchDriverToNewWindow("\n" +
                "\tNew Entity");
    }
    @And("User assign {string} as Resources")
    public void userAssignAsResources(String string) throws InterruptedException {
        ut.waitpageload(2);
        rp.clickOnResourceTab();
        Thread.sleep(500);
        rp.selectResource(string);
        rp.selectResourceConfirmation(string);
        ut.waitTillProcessingIsGone();
    }

    @And("User click on save and close Button of AssignResourceTab")
    public void userClickOnSaveAndCloseButtonOfAssignResourceTab() throws InterruptedException {
        rp.clickOnSaveAndCloseButtonOfResourcesTab();
        ut.waitTillNumberOfWindowsAppear(2);
        ut.switchTONumberedWindow(2);
        ut.getallWindoeNames();
        System.out.println(ut.getCurrentWindowName());
        System.out.println("save and close done");


    }
}
