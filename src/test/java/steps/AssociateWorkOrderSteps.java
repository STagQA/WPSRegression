package steps;

import conceptmain.pages.*;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.assertj.core.api.SoftAssertions;

public class AssociateWorkOrderSteps {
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
    AssociateWorkOrdersPage awp=new AssociateWorkOrdersPage();

    static {
        log = LogManager.getLogger(AssociateWorkOrderSteps.class);
    }
    @And("User click on Associate Work Orders Tab")
    public void userClickOnAssociateWorkOrdersTab() throws InterruptedException {
        ut.waitpageload(2);
        Thread.sleep(500);
        System.out.println("AWO method implemented");
        System.out.println(ut.getCurrentWindowName());
        wom.clickOnAssociateWorkOrdersTab();
    }

    @And("User click on Associated linked Work Order")
    public void userClickOnAssociatedLinkedWorkOrder() {
        boolean answer=awp.verifyWOIsVisible();
        SoftAssertions softly=new SoftAssertions();
        softly.assertThat(answer);
        softly.assertAll();
        awp.clickOnAssocitedWO();



    }

    @And("User click on associated Word Oder Edit button")
    public void userClickOnAssociatedWordOderEditButton() throws InterruptedException {
        awp.clickonAssociatedWoEditButton();
        Thread.sleep(5000);
        ut.getallWindoeNames();
        ut.switchTONumberedWindow(3);
        ut.maximizeWindow();
    }
}
