package steps;

import conceptmain.pages.MainPage;
import conceptmain.pages.WOManagementPage;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class WOcreateSteps {
    public static final Logger log;
    MainPage mp=new MainPage();
    Utilities ut=new Utilities();
    WOManagementPage wom=new WOManagementPage();

    static {
        log = LogManager.getLogger(WOcreateSteps.class);
    }


    //This step will check if WO exist or not
    @And("Click on AdvancedHelpdeskTab")
    public void clickOnAdvancedHelpdeskTab() throws InterruptedException {
      wom.generateWorkOrder(true,"Air Con | HS- Air Con Fault - Repair - ","CWR - Cushman & Wakefield Reactive","000000 - Whole Estate","- Whole Estate - 000000-000");

    }
}
