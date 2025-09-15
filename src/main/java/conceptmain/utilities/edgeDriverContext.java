package conceptmain.utilities;

import org.openqa.selenium.WebDriver;

public class edgeDriverContext {
    private WebDriver afpDriver;

    public void setAfpDriver(WebDriver driver) {
        this.afpDriver = driver;
    }

    public WebDriver getAfpDriver() {
        return this.afpDriver;
    }

    public void closebrowser(){
        if(afpDriver != null){
            try {
                afpDriver.quit();
                System.out.println("Edge driver is closed");
            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
}
