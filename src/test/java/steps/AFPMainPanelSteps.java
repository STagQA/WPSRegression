package steps;

import conceptmain.pages.AFPMain;
import conceptmain.pages.AFPPreapprivals;
import conceptmain.utilities.AFPUtilities;
import conceptmain.utilities.edgeDriverContext;
import io.cucumber.java.en.And;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AFPMainPanelSteps {

    public static final Logger log;
    static {
        log = LogManager.getLogger(AssignResourceSteps.class);
    }
    private final edgeDriverContext context;
    private AFPPreapprivals afppre;
    private AFPMain afpmain;
    AFPUtilities aup=new AFPUtilities();
    public AFPMainPanelSteps(edgeDriverContext context) {
        this.context = context;
    }

    @And("User click on AFP main panel option {string}")
    public void userClickOnAFPMainPanelOption(String string) throws InterruptedException {
        afpmain=new AFPMain(context.getAfpDriver());
        afpmain.clickonMainOption(string);


        /*Thread.sleep(3000);*/
    }
}
