package conceptmain.driverfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class AFPDriver {
    WebDriver AFPDriver;
    public void openEdgeDriver(){
        AFPDriver=new EdgeDriver();
        AFPDriver.get("https://stageinvoicing.dwp-estates-integrator.co.uk/invoicing/PreapproveAFP");
    }
}
