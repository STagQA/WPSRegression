package steps;

import conceptmain.pages.GeneralTabPage;
import conceptmain.pages.LognotesPage;
import conceptmain.pages.MainPage;
import conceptmain.pages.WOManagementPage;
import conceptmain.utilities.TestContext;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.appender.rolling.SizeBasedTriggeringPolicy;

public class WOCreateSteps {
    public static final Logger log;
    MainPage mp=new MainPage();
    Utilities ut=new Utilities();
    WOManagementPage wom=new WOManagementPage();
    LognotesPage lp=new LognotesPage();
    GeneralTabPage gp=new GeneralTabPage();

    static {
        log = LogManager.getLogger(WOCreateSteps.class);
    }

   //by default make it true in order to generate new WO ,false to work on prevoiuse one
    @And("User click on AdvancedHelpDesk and create new WO with {string},{string},{string},{string},{string},{string} credentials")
    public void userClickOnAdvancedHelpDeskAndCreateNewWOWithCredentials(String problemTypeOption, String contractTypeOption, String buildingTypeOption, String locationTypeOption, String sourceTypeOption, String servType) throws InterruptedException {
        wom.generateWorkOrder(true,problemTypeOption,contractTypeOption,buildingTypeOption,locationTypeOption,sourceTypeOption,servType);
        String name=wom.returnWOName();
        TestContext.setWorkOrderName(name);
        log.info("Created WorkOrder Name: "+name);
        String workOrderID=TestContext.getWorkOrderName().split("-")[0];
        System.out.println(name);
    }

    @And("User comeback on main Work Order page")
    public void userComebackOnMainWorkOrderPage() throws InterruptedException {
        ut.executeCloseWindow(1);
        ut.waitTillNumberOfWindowsAppear(2);
        ut.switchTONumberedWindow(2);
        ut.waitpageload(5);
        Thread.sleep(500);
    }

}
