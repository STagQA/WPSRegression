package steps;

import conceptmain.pages.*;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DocumnetsSteps {

    public static final Logger log;
    MainPage mp=new MainPage();
    Utilities ut=new Utilities();
    WOManagementPage wom=new WOManagementPage();
    LognotesPage lp=new LognotesPage();
    newLognotesPage nlp = new newLognotesPage();
    GeneralTabPage gp=new GeneralTabPage();
    DocumentsPage dp=new DocumentsPage();
    newDocumentsPage ndp=new newDocumentsPage();
    static {
        log = LogManager.getLogger(DocumnetsSteps.class);
    }
    @And("User click on Documents Tab")
    public void userClickOnDocumentsTab() {
        ut.waitTillProcessingIsGone();
        wom.clickOnDocumentsTab();

    }

    @And("User fill WO details as {string} class as {string} and Sub class as {string}")
    public void userFillWODetailsAsClassAsAndSubClassAs(String Wodetails, String Class, String SubClass) throws InterruptedException {
        dp.clickOnNewDocPlusSign();
        ut.switchDriverToNewWindow("New Entity");
        ndp.fillWodetailsTab(Wodetails);
        ndp.selectDocClass(Class);
        ndp.selectDocSubClass(SubClass);

    }

    @And("Select reposiratory as {string}")
    public void selectReposiratoryAs(String repo) throws InterruptedException {
        ndp.selectrepository(repo);
    }

    @And("User Upload document")
    public void userUploadDocument() {
        ndp.uploadDocument();
    }

    @And("User click on Save and close Button of DocumentTab")
    public void userClickOnSaveAndCloseButtonOfDocumentTab() throws InterruptedException {
      ndp.clickonDocumentSaveAndCloseButton();
      Thread.sleep(500);
      ut.getallWindoeNames();
    }
}
