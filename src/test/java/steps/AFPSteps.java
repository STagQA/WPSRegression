package steps;

import conceptmain.driverfactory.AFPDriver;
import conceptmain.pages.AFPMain;
import conceptmain.utilities.edgeDriverContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import conceptmain.utilities.edgeDriverContext;

public class AFPSteps {
    public static final Logger log;
    static {
        log = LogManager.getLogger(AFPSteps.class);
    }
    private final edgeDriverContext context;
    private AFPMain afpMain;

    public AFPSteps(edgeDriverContext context) {
        this.context = context;
    }

    @Then("User Switch to AFP invoice module software")
    public void userSwitchToAFPInvoiceModuleSoftware() throws InterruptedException {
        WebDriver driver=AFPDriver.openAFPModule();
        Thread.sleep(3000);
        context.setAfpDriver(driver);
    }


    @And("User close the AFP Module")
    public void userCloseTheAFPModule() {
        context.closebrowser();
    }


}
