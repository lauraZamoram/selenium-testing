package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.LocatorsYOPmailPage;

public class YOPmailPage extends BasePage {

    @FindBy(className = LocatorsYOPmailPage.NAME_INPUT_FIELD)
    private WebElement nameInputField;


    public YOPmailPage(WebDriver driver) {
        super(driver);
    }

    

}
