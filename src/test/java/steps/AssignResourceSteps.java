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
    @And("User click on AssignTab")
    public void userClickOnAssignTab() {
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
        rp.selectResource(string);

    }

    @And("User click on save and close Button of AssignResourceTab")
    public void userClickOnSaveAndCloseButtonOfAssignResourceTab() throws InterruptedException {
        rp.clickOnSaveAndCloseButtonOfResourcesTab();
        ut.waitpageload(2);
        ut.waitTillProcessingIsGone();
        /*Thread.sleep(5000);*/
        ut.getallWindoeNames();
        ut.getCurrentWindowName();
        System.out.println("save and close done");
        ut.waitpageload(3);
       /* Thread.sleep(500);*/
    }
}
