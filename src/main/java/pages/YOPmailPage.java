package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import data.InputFields;
import pages.locators.LocatorsYOPmailPage;

/**
 * Page object  to interact with the YOPmail page.
 */
public class YOPmailPage extends BasePage implements InputFields,LocatorsYOPmailPage{

    @FindBy(className = NAME_INPUT_FIELD)
    private WebElement nameInputField;

    @FindBy(css = ENTER_NAME_BUTTON)
    private WebElement enterNameButton;

    @FindBy(id = WRITE_EMAIL_BUTTON)
    private WebElement writeEmailButton;

    @FindBy(css = RECIPIENT_FIELD)
    private WebElement recipientField;

    @FindBy(id = SUBJECT_FIELD)
    private WebElement subjectField;

    @FindBy(id = MESSAGE_FIELD)
    private WebElement messageField;

    @FindBy(id = SEND_EMAIL_BUTTON)
    private WebElement sendEmailButton;

    @FindBy(id  = SENT_MESSAGE_DIV)
    private WebElement sentMessageDiv;


    /**
     * Initializes the page object with WebDriver instance.
     * @param driver The WebDriver instance.
     */
    public YOPmailPage(WebDriver driver) {
        super(driver);
    }

    
    /**
     * Enters the specified email name into the input field and clicks the enter button.
     * @param emailName The email name to enter.
     * @return The current YOPmailPage instance for method chaining.
     */
    public YOPmailPage enterEmailName(String emailName){
        inputString(nameInputField, emailName);
        clickElement(enterNameButton);
        logger.info("It was used the email name: {}", emailName);
        return this;
    }

    /**
     * Writes an email without sending it.
     * Switches to the email frame.
     * @param message The message content to include in the email.
     * @return The current YOPmailPage instance for method chaining.
     */
    public YOPmailPage writeEmail(String message){
        clickElement(writeEmailButton);
        driver.switchTo().frame("ifmail");
        inputString(recipientField, RECIPIENT_EMAIL);
        inputString(subjectField, SUBJECT);
        inputString(messageField, message);
        
        logger.info("Message is ready to send");
        return this;
    }

    /**
     * Sends the email by clicking the send button and returns the sent message confirmation text.
     * Switches to another frame to access the sent message div.
     * @return The text content of the sent message confirmation.
     */
    public String sendEmail(){
        clickElement(sendEmailButton);
        logger.info("Email has been sent");
        driver.switchTo().defaultContent();
        driver.switchTo().frame(2);
        return getText(sentMessageDiv);
    }
}
