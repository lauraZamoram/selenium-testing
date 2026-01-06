package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import data.InputFields;
import pages.locators.LocatorsYOPmailPage;
import utils.LoggerConfig;

/**
 * Page object class for interacting with the YOPmail page.
 * Provides methods to enter email names, write emails, and send them.
 */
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

    @FindBy(id = LocatorsYOPmailPage.SEND_EMAIL_BUTTON)
    private WebElement sendEmailButton;

    @FindBy(id  = LocatorsYOPmailPage.SENT_MESSAGE_DIV)
    private WebElement sentMessageDiv;


    /**
     * Constructor for YOPmailPage.
     * Initializes the page object with the provided WebDriver instance.
     *
     * @param driver The WebDriver instance for browser interactions.
     */
    public YOPmailPage(WebDriver driver) {
        super(driver);
    }

    
    /**
     * Enters the specified email name into the input field and clicks the enter button.
     *
     * @param emailName The email name to enter.
     * @return The current YOPmailPage instance for method chaining.
     */
    public YOPmailPage enterEmailName(String emailName){
        inputString(nameInputField, emailName);
        clickElement(enterNameButton);
        LoggerConfig.logger.info("The email name: "+ emailName + " was used");
        return this;
    }

    /**
     * Writes an email by clicking the write button, switching to the email frame,
     * and filling in the recipient, subject, and message fields.
     *
     * @param message The message content to include in the email.
     * @return The current YOPmailPage instance for method chaining.
     */
    public YOPmailPage writeEmail(String message){
        clickElement(writeEmailButton);
        driver.switchTo().frame("ifmail");
        inputString(recipientField, InputFields.RECIPIENT_EMAIL);
        inputString(subjectField, InputFields.SUBJECT);
        inputString(messageField, message);
        
        LoggerConfig.logger.info("Message is ready to send");
        return this;
    }

    /**
     * Sends the email by clicking the send button and retrieves the sent message confirmation text.
     * Switches back to the default content and then to another frame to access the sent message div.
     *
     * @return The text content of the sent message confirmation.
     */
    public String sendEmail(){
        clickElement(sendEmailButton);
        LoggerConfig.logger.info("Email has been sent");
        
        driver.switchTo().defaultContent();
        driver.switchTo().frame(2);
        
        return getText(sentMessageDiv);
    }
}
