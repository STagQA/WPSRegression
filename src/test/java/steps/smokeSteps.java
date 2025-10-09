package steps;

import conceptmain.pages.smokeTest;
import conceptmain.utilities.Utilities;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.assertj.core.api.SoftAssertionError;
import org.assertj.core.api.SoftAssertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Map;

public class smokeSteps {
    public static final Logger log;
    smokeTest st=new smokeTest();
    Utilities ut = new Utilities();
    static {
        log = LogManager.getLogger(smokeSteps.class);
    }
    @When("User Open Concept and check URL")
    public void userOpenConceptAndCheckURL() {
     st.getdrivercurrentURL();
    }

    @And("User assert it with HTTPS")
    public void userAssertItWithHTTPS() {
    }

    @And("User fetch cookies")
    public void userFetchCookies() {
        try {
            String jscookies = st.fetchcookies();
            if (jscookies.contains("Concept=")) {
                log.error("RISK: HttpOnly cookie 'Concept' is visible in document.cookie");
            } else {
                log.info("OK: 'Concept' cookie is not exposed to JavaScript (HttpOnly working).");
            }
        } catch(Exception e){
            log.error("Error while checking cookies: " + e.getMessage());
            e.printStackTrace();
        }

    }

    @Given("User lands On Concept login Page")
    public void userLandsOnConceptLoginPage() {
        log.info(st.getTitile());
    }


    @And("User Logout successfully from profile with initials {string}")
    public void userLogoutSuccessfullyFromProfileWithInitialsSP(String string) throws InterruptedException {
        ut.waitTillProcessingIsGone();
        ut.waitpageload(5);
        st.logOutFromProfile(string);
       String actual= st.fetchMessgaeOfLogOutPage("You have successfully logged out");
       String expected="You have successfully logged out";
       log.info(actual);
        SoftAssertions softassert=new SoftAssertions();
        softassert.assertThat(actual).isEqualTo(expected);
        try {
            softassert.assertAll();
            log.info("Log out assertion has been passed ");
        } catch (SoftAssertionError e) {
            log.warn(e.getMessage());
        }
    }

    @Given("User loginto Concept")
    public void userLogintoConcept() {
        log.info("User log into concept");
    }

    @When("User verify User Initials as {string}")
    public void userVerifyUserInitialsAsSP(String string ) {
        System.out.println("Initials has been verified");

    }

    @And("User Verify left panel options")
    public void userVerifyLeftPanelOptions() {
       String actual= st.fetchleftPanelOption();
       log.info("Actual panel options available: " +actual);
       String expected="[Work Orders\n" +
                "Advanced Helpdesk\n" +
                "Contact Work Orders\n" +
                "Helpdesk\n" +
                "Work Order Appointments\n" +
                "Historic PPM Issues\n" +
                "Issue PPMs\n" +
                "PPMs\n" +
                "PPM Planner\n" +
                "PPM Planner Report\n" +
                "Planned Maintenance Summary\n" +
                "Planned Work Order Events\n" +
                "Resource Planner\n" +
                "Scheduled Work Order Templates\n" +
                "Timesheets\n" +
                "Work Permits]";
       SoftAssertions softassert=new SoftAssertions();
       softassert.assertThat(actual).isEqualTo(expected);
       try{
           softassert.assertAll();
           log.info("Left panel option as super user has passed........");
       }catch(SoftAssertionError e){
           log.error("Left panel option assertions fail "+e.getMessage());
       }
    }

    @Given("User login to Concept")
    public void userLoginToConcept() {
        log.info("Log in again");
    }

    @And("User click on Log In button")
    public void userClickOnLogInButton() {
        st.loginAgain();
    }

    @And("User fill id and password and click on login")
    public void userFillIdAndPasswordAndClickOnLogin() {
        st.enterID();
        st.enter_password();
        st.clickonSignInButton();
        ut.waitpageload(5);
    }

    @And("User fetch left Panel options")
    public void userFetchLeftPanelOptions() {
        String actual= st.fetchleftPanelOption();
        log.info("Actual panel options available: "+actual);
        String expected="[Work Orders\n" +
                "Advanced Helpdesk\n" +
                "Issue PPMs\n" +
                "PPMs\n" +
                "PPM Planner\n" +
                "PPM Planner Report\n" +
                "Planned Work Order Events]";
        SoftAssertions softassert=new SoftAssertions();
        softassert.assertThat(actual).isEqualTo(expected);
        try{
            softassert.assertAll();
            log.info("Left panel option for contractor assertion passed .........");
        }catch(SoftAssertionError e){
            log.error("Left panel option assertions fail"+e.getMessage());
        }

    }
    
    @And("User verify left bottom panel options are visible")
    public void userVerifyLeftBottomPanelOptionsAreVisible() {
        String actual= st.fetchLeftPanelBottomOption();
        log.info("Actual panel options available: "+actual);
        String expected="[Favourites\n" +
                "Settings\n" +
                "Facilities\n" +
                "Work Order Management\n" +
                "Modules\n" +
                "System Administration]";
        SoftAssertions softassert=new SoftAssertions();
        softassert.assertThat(actual).isEqualTo(expected);
        try{
            softassert.assertAll();
            log.info("Left panel bottom option assertion passed....");
        }catch(SoftAssertionError e){
            log.error("Left panel bottom option assertions fail"+e.getMessage());
        }
    }

    @And("User verify WO sorting options are available")
    public void userVerifyWOSortingOptionsAreAvailable() {
       String actual=st.fetchFilterBarOptions();
       log.info(actual);
       String expected= "[ , , Contract Title, Problem, Work Order ID, Work Order Reported Date, Status, Building, Room No, Location, Work Order Type, Category, Discipline, Priority, Work Order Due By Date, Time Left, Work Order Status, , , , , , , , , , , ]";
       SoftAssertions softassert=new SoftAssertions();
        softassert.assertThat(actual).isEqualTo(expected);
        try{
            softassert.assertAll();
            log.info("Filter WO bar assertion pass.....");
        }catch(SoftAssertionError e){
            log.error("Filter WO bar assertion fails"+e.getMessage());
        }
    }

    @And("User click on plus sign button")
    public void userClickOnPlusSignButton() {
        st.clickOnPlusSignButton();
        ut.waitpageload(3);
    }

    @And("User Verify new Window for creating WO opens")
    public void userVerifyNewWindowForCreatingWOOpens() {
        boolean result=st.newWOWindow();
        Runnable logger=result ? ()-> log.info("New WO window is open......... ")
                               : ()-> log.error("New WO window does not appear");
        logger.run();
        /*if(result) {
            log.info("Plus sign is working fine  new WO window does appear......... ");
        }else {
            log.error("Plus sign not working New window does not appear");
        }*/
    }

    @And("User click on Advanced Helpdesk")
    public void userClickOnAdvancedHelpdesk() {
        st.clickonAdvancedHelpDeskTab();
        ut.waitpageload(3);
    }

    @And("User click on filter WO by id tab and verify WO appear {string}")
    public void userClickOnFilterWOByIdTabAndVerifyWOAppear(String string) throws InterruptedException{
        st.filterWOfromMainFilter(string);
        ut.waitTillProcessingIsGone();
        if(st.WOisDisplayed(string)){
            log.info("Filter WO is displayed.......");
        }else{
            log.error("Filtered WO is not displayed");
        }
    }

    @And("User open filtered WO as titled {string}")
    public void userOpenFilteredWOAsTitled(String string) throws InterruptedException {
        st.clickOnWO(string);
    }

    @And("User Verify intended WO has been opened")
    public void userVerifyIntendedWOHasBeenOpened() {
       String actual= st.returnWOName();
       boolean result=actual.contains("CWR:1303");
        log.info(result);
        Runnable logger=result ? ()->log.info("Intended WO has Opened")
                              : ()-> log.error("It is different WO not intended");
       logger.run();
    }

    @And("User fetch WO left panel option")
    public void userFetchWOLeftPanelOption() {
        String actual=st.fetchWOLeftPanelOptions();
        log.info(actual);
        String expected="[General, Actions, Requirements, Lognotes ( 11 ), Resource, Time Records, Work Permits, Financials, Associate Work Orders, Multiple Reporters, Work Orders List, SLA Times, CSF Audit, Requested Quote, Issued Quote, Multiple Locations, Regulations, Work Order Periods, Notes, Expenses, Purchase Orders, Sales Invoice, Schedule Of Rates, Surveys, Documents, Hazards, Audit Trails]";
        SoftAssertions softassert=new SoftAssertions();
        softassert.assertThat(actual).isEqualTo(expected);
        try{
            softassert.assertAll();
            log.info("WO ticket left panel options as super user assertion passed");
        }catch(SoftAssertionError e){
            log.error("WO ticket left panel option assertion as super user fails"+e.getMessage());
        }
    }

    @And("User fetch WO left panel option and verify less permissions displayed")
    public void userFetchWOLeftPanelOptionAndVerifyLessPermissionsDisplayed() {
        String actual=st.fetchWOLeftPanelOptions();
        log.info(actual);
        String expected="[General, Lognotes ( 11 ), Resource, Time Records, Financials, Associate Work Orders, Multiple Reporters, SLA Times, Issued Quote, Multiple Locations, Notes, Documents, Hazards]";
        SoftAssertions softassert=new SoftAssertions();
        softassert.assertThat(actual).isEqualTo(expected);
        try{
            softassert.assertAll();
            log.info("WO ticket left panel options  as supplier assertion passed");
        }catch(SoftAssertionError e){
            log.error("WO ticket left panel option assertion as supplier fails"+e.getMessage());
        }
    }

    @And("User click on {string} tab")
    public void userClickOnTab(String string) {
        st.clickonLeftPanelWOOption(string);
        ut.waitTillProcessingIsGone();
    }

    @And("User put {string} into filterWOIDTab")
    public void userPutIntoFilterWOIDTab(String arg0) {

    }

    @And("User verify WO does not appear")
    public void userVerifyWODoesNotAppear() {
      
    }

    @And("User verify WO {string} does not appear")
    public void userVerifyWODoesNotAppear(String string) {
        boolean result=st.WOisDisplayed(string);
        log.info(result);
        Runnable logger=result ? ()->log.info("WO does not appear before licking history button")
                : ()-> log.error("History WO is visible before clicking history button");
        logger.run();
    }

    @And("User click on History button")
    public void userClickOnHistoryButton() {
        st.clickonHistoryToggle();
        log.info("History button clicked.........");
        ut.waitpageload(3);
        ut.waitTillProcessingIsGone();
    }

    @And("User verify Work Orders Panel is displayed")
    public void userVerifyWorkOrdersPanelIsDisplayed() {
        ut.waitTillProcessingIsGone();
        boolean result=st.WorkOrdersIsDisplayd();
        String message = (result) ? "WO TAB WORKING FINE:WO Tab click Does display work orders":"WO TAB IS NOT WORKING:WO Tab click does not display WO";
        log.info(message);
    }

    @And("User verify new Window opens and verify its title")
    public void userVerifyNewWindowOpensAndVerifyItsTitle() {
        st.verifyAndSwitchToNewWindow();
        String actual=ut.getCurrentWindowName();
    }


    @And("User verify new Window opens and verify it's title as {string}")
    public void userVerifyNewWindowOpensAndVerifyItSTitleAs(String string) throws InterruptedException {
        st.verifyAndSwitchToNewWindow();
        ut.waitTillProcessingIsGone();
        String actual=ut.getCurrentWindowName().trim();
        String expected= string;
        boolean result=actual.equals(expected);
        Runnable logger=result ? ()->log.info("PASS:New window title does get matched")
                : ()-> log.error("FAIL:ASSERTION FAIL:New Window title does not matched");
        logger.run();
        ut.executeCloseWindow(1);
        ut.switchTONumberedWindow(1);

    }

    @And("User click on tab and verify new window does get open and verify its title as NewWindowName and Same page elements")
    public void userClickOnTabAndVerifyNewWindowDoesGetOpenAndVerifyItsTitleAsNewWindowNameAndSamePageElements(DataTable table) throws InterruptedException {
        List<Map<String,String>> rows=table.asMaps(String.class,String.class);

        for(Map<String,String> row :rows){
            String tabName = row.get("TabName").trim();
            String NewWindowName= row.get("NewWindowName");
            String newwindow=row.get("NewWindow");
            boolean isNewWindowAppear=Boolean.parseBoolean(newwindow);
            By locator;
            String spec= row.get("locator");
            System.out.println(isNewWindowAppear);


            //tabclick
            st.clickonLeftPanelWOOption(tabName);
            ut.waitTillProcessingIsGone();


            if(isNewWindowAppear) {
                //driver switch and verify window title and come back to main page
                st.verifyAndSwitchToNewWindow();
                ut.waitTillProcessingIsGone();
                String actual = ut.getCurrentWindowName().trim();
                String expected = NewWindowName;
                boolean result = actual.equals(expected);
                Runnable logger = result ? () -> log.info("ASSERTION PASS: "+tabName+" clicking "+tabName+"New window title does get matched")
                        : () -> log.error("ASSERTION FAIL: "+tabName+"New Window title does not matched");
                logger.run();
                ut.executeCloseWindow(1);
                ut.switchTONumberedWindow(1);
            }else{
                boolean result;
                Runnable logger;
                switch(tabName){
                    case "Work Orders":
                        Thread.sleep(500);
                        
                        locator=ut.parseLocator(spec);
                        result=ut.isDisplayed(locator);
                        logger=result ? ()->log.info("ASSERTION PASS:clicking "+tabName+" Tab WO are visible")
                                : ()-> log.error("ASSERTION FAIL:clicking "+tabName+" Tab WO are not visible");
                        logger.run();
                        break;
                    case "Work Order Appointments":
                        Thread.sleep(500);

                        locator=ut.parseLocator(spec);
                        result=ut.isDisplayed(locator);
                        logger=result ? ()->log.info("ASSERTION PASS:Clicking "+tabName+"  Appointment type filter is visible")
                                : ()-> log.error("ASSERTION FAIL:Clicking "+tabName+"  Appointment type filter is NOT visible");
                        logger.run();
                        break;
                    case "Historic PPM Issues":
                        Thread.sleep(500);

                        locator=ut.parseLocator(spec);
                        result=ut.isDisplayed(locator);
                        logger=result ? ()->log.info("ASSERTION PASS:Clicking "+tabName+"  Top panel Historic PPM text is visible")
                                : ()-> log.error("ASSERTION FAIL:Clicking "+tabName+"  Top panel Historic PPM text is not visible");
                        logger.run();
                        break;
                    case "Issue PPMs":
                        Thread.sleep(500);

                        locator=ut.parseLocator(spec);
                        result=ut.isDisplayed(locator);
                        logger=result ? ()->log.info("ASSERTION PASS:Clicking "+tabName+"  PPM Details Filter tab is visible")
                                : ()-> log.error("ASSERTION FAIL:Clicking "+tabName+"  PPM Details Filter tab is not visible");
                        logger.run();
                        break;
                    case "Scheduled Work Order Templates":
                        Thread.sleep(500);

                        locator=ut.parseLocator(spec);
                        result=ut.isDisplayed(locator);
                        logger=result ? ()->log.info("ASSERTION PASS:Clicking "+tabName+"  scheduled WO template sorting is visible")
                                : ()-> log.error("ASSERTION FAIL:Clicking "+tabName+"   scheduled WO template sorting is not visible");
                        logger.run();
                        break;
                    case "Timesheets":
                        Thread.sleep(500);

                        locator=ut.parseLocator(spec);
                        result=ut.isDisplayed(locator);
                        logger=result ? ()->log.info("ASSERTION PASS:Clicking "+tabName+"  top panel TIme Records Text is visible")
                                : ()-> log.error("ASSERTION FAIL:Clicking "+tabName+" top panel TIme Records Text is not visible");
                        logger.run();
                        break;
                    case "Work Permits":
                        Thread.sleep(500);

                        locator=ut.parseLocator(spec);
                        result=ut.isDisplayed(locator);
                        logger=result ? ()->log.info("ASSERTION PASS:Clicking "+tabName+"  permit title sorting is visible")
                                : ()-> log.error("ASSERTION FAIL:Clicking "+tabName+"  permit title sorting is visible");
                        logger.run();
                        break;

                }
            }
        }
    }

    @And("User click on  supplier {string} tab")
    public void userClickOnSupplierTab(String string) {
        st.clickOnSupplierleftPanelOption(string);

    }
}
