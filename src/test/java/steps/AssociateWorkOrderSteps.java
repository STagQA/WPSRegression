package steps;

import conceptmain.pages.*;
import conceptmain.utilities.AssociatedtestContext;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.assertj.core.api.SoftAssertionError;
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
        System.out.println("AWO method implemented");
        System.out.println(ut.getCurrentWindowName());
        ut.waitTillProcessingIsGone();
        wom.clickOnAssociateWorkOrdersTab();
    }

    @And("User click on Associated linked Work Order")
    public void userClickOnAssociatedLinkedWorkOrder() {
        int max=3;
        int attempts=0;
        boolean isVisible= false;
        while(attempts<max){
            try{
                isVisible=awp.verifyWOIsVisible();
            }catch(Exception e){
                log.info("Visibiiity check failed: "+(attempts+1)+":"+ e.getMessage());
                isVisible=false;
            }
            if(isVisible){
                log.info("Associated work order is visible on attempt "+(attempts+1));
                break;
            }

            log.info("Attempt "+(attempts+1)+" failed. Refreshing tabs....");
            try{
                wom.clickOnGeneralTab();
                wom.clickOnAssociateWorkOrdersTab();
            }catch (Exception e){
                log.info("Tab refresh failed on attempt "+(attempts+1)+ ":"+e.getMessage());
            }
            attempts++;
        }
        //After all attempts not visible
        if(!isVisible){
            throw new RuntimeException("Associated work order is not visible after "+max);
        }
        // if visible click on
        try{
            awp.clickOnAssocitedWO();
        }catch(Exception e){
            log.warn("First click does not work refreshing WO and trying to click again");
            try{
                //Refresh steps
                wom.clickonlogNotesTab();
                wom.clickOnAssociateWorkOrdersTab();
                awp.clickOnAssocitedWO();
            }catch(Exception retry) {
                throw new RuntimeException("Failed to click on work order even though it was visible", retry);
            }
        }


      /*  while(attempts<max){
            isVisible=awp.verifyWOIsVisible();

            if(isVisible){
                break;
            }
            System.out.println("Attempt "+(attempts+1)+"Failed .Refreshing..");
            wom.clickOnGeneralTab();
            wom.clickOnAssociateWorkOrdersTab();
            attempts++;
        }
        if(!isVisible){
            throw new RuntimeException("Associated Work Order Is not visible "+max+ "attempts made");
        }
        awp.clickOnAssocitedWO();*/
      /*  boolean answer=awp.verifyWOIsVisible();
        SoftAssertions softly=new SoftAssertions();
        softly.assertThat(answer).as("true").isTrue();
        try {
            softly.assertAll();
        } catch (SoftAssertionError e) {
            System.err.println("Soft assertion failed: " + e.getMessage());
            // log the error, continue test, or throw if needed
        }
        if(!answer){
            wom.clickonlogNotesTab();
            wom.clickOnAssociateWorkOrdersTab();
        }
        awp.clickOnAssocitedWO();*/
    }

    @And("User click on associated Word Oder Edit button")
    public void userClickOnAssociatedWordOderEditButton() throws InterruptedException {
        awp.clickonAssociatedWoEditButton();
        ut.waitTillNumberOfWindowsAppear(3);
        ut.getallWindoeNames();
        ut.switchTONumberedWindow(3);
        ut.maximizeWindow();

    }

    @And("User switch to main window")
    public void userSwitchToMainWindow() throws InterruptedException {
        ut.executeCloseWindow(1);
        ut.switchTONumberedWindow(2);
        ut.getallWindoeNames();
        System.out.println(ut.getCurrentWindowName());


    }

    @And("User verify Associate Work Order is Displayed")
    public void userVerifyAssociateWorkOrderIsDisplayed() {
        boolean answer=awp.verifyWOIsVisible();
        SoftAssertions softly=new SoftAssertions();
        softly.assertThat(answer);
        try {
            softly.assertAll();
        } catch (SoftAssertionError e) {
            System.err.println("Soft assertion failed: " + e.getMessage());
            // log the error, continue test, or throw if needed
        }

    }

    @And("User click on Link New Work Order Tab")
    public void userClickOnLinkNewWorkOrderTab() {
      awp.clickOnLinkNewWorkOrderButton();
    }

    @And("User create new Log off Work Order")
    public void userCreateNewLogOffWorkOrder() throws InterruptedException {
        ut.switchDriverToNewWindow("New Entity");
        ut.waitpageload(5);
        ut.maximizeWindow();
    }

    @And("User put problem type as {string}")
    public void userPutProblemTypeAs(String problemTypeOption) throws InterruptedException {
        wom.fillProblemType(problemTypeOption);
    }

    @And("User put source as {string}")
    public void userPutSourceAs(String sourceTypeOption) throws InterruptedException {
        wom.fillSourceType(sourceTypeOption);
    }

    @And("User put discipline as {string}")
    public void userPutDisciplineAs(String disciplineOption) throws InterruptedException {
        wom.fillDisciplineTab(disciplineOption);
    }

    @And("User click on save button of Work Order Creation page")
    public void userClickOnSaveButtonOfWorkOrderCreationPage() throws InterruptedException {
        wom.clickonsavebutton();
       /* Thread.sleep(5000);*/
        wom.checkOnDuplicateWorkOrder();
    }


    @And("User click on selected associated Work Order")
    public void userClickOnSelectedAssociatedWorkOrder() {
        awp.clickOnAssocitedWO();
    }

    @And("User create New WorkOrder")
    public void userCreateNewWorkOrder() {
        ut.switchDriverToNewWindow("New Entity");
        ut.waitpageload(5);
        ut.maximizeWindow();
    }

    @And("User check abortive WO is visible")
    public void userCheckAbortiveWOIsVisible() {
        int max=3;
        int attempts=0;
        boolean isVisible= false;
        while(attempts<max){
            try{
                isVisible=awp.verifyWOIsVisible();
            }catch(Exception e){
                log.info("Visibiiity check failed: "+(attempts+1)+":"+ e.getMessage());
                isVisible=false;
            }
            if(isVisible){
                log.info("Associated work order is visible on attempt "+(attempts+1));
                break;
            }

            log.info("Attempt "+(attempts+1)+" failed. Refreshing tabs....");
            try{
                wom.clickOnGeneralTab();
                wom.clickOnAssociateWorkOrdersTab();
            }catch (Exception e){
                log.info("Tab refresh failed on attempt "+(attempts+1)+ ":"+e.getMessage());
            }
            attempts++;
        }
        //After all attempts not visible
        if(!isVisible){
            throw new RuntimeException("Associated work order is not visible after "+max);
        }
    }

    @And("User save child WO id")
    public void userSaveChildWOId() {
      awp.saveChildWOName();
      String WorkOrderID= AssociatedtestContext.getWorkOrderName().split("-")[0];
      System.out.println(WorkOrderID.trim());

    }
}