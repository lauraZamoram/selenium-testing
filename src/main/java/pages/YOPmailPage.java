package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.LocatorsYOPmailPage;
import utils.LoggerConfig;

public class YOPmailPage extends BasePage {

    @FindBy(className = LocatorsYOPmailPage.NAME_INPUT_FIELD)
    private WebElement nameInputField;

    @FindBy(css = LocatorsYOPmailPage.ENTER_NAME_BUTTON)
    private WebElement enterNameButton;

    @FindBy(id = LocatorsYOPmailPage.WRITE_EMAIL_BUTTON)
    private WebElement writeEmailButton;

    @FindBy(css = LocatorsYOPmailPage.RECIPIENT_FIELD)
    private WebElement recipientField;

    @FindBy(id = LocatorsYOPmailPage.SUBJECT_FIELD)
    private WebElement subjectField;

    @FindBy(id = LocatorsYOPmailPage.MESSAGE_FIELD)
    private WebElement messageField;


    public YOPmailPage(WebDriver driver) {
        super(driver);
    }

    
    public YOPmailPage enterEmailName(String emailName){
        inputString(nameInputField, emailName);
        clickElement(enterNameButton);
        LoggerConfig.logger.info("The email name: "+ emailName + " was used");
        return this;
    }

    public YOPmailPage writeEmail(String message){
        clickElement(writeEmailButton);
        clickElement(recipientField);
        inputString(recipientField, "gcp_costs@yopmail.com");
        //inputString(subjectField, "defaul subject");
        //inputString(messageField, message);
        LoggerConfig.logger.info("Message is ready to send");
        return this;
    }
}
