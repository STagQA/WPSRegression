package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FinanceTab extends Utilities {
    public FinanceTab() {
        PageFactory.initElements(driver, this);

    }

}
