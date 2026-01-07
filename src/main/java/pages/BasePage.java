package pages;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.PageFactory;
import utils.decorators.ClickAction;
import utils.decorators.ClickActionImpl;
import utils.decorators.LoggingClickDecorator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Abstract base class for page objects that provides common 
 * functionality for interacting with web elements.
 */
public abstract class BasePage {

    protected static final Logger logger = LoggerFactory.getLogger(BasePage.class);
    protected ClickAction clickAction;

    private WebDriverWait wait;
    public WebDriver driver;

    /**
     * Initializes the WebDriver instance, sets up PageFactory,
     * and initializes the WebDriverWait.
     * @param driver The WebDriver instance used.
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        initWait();
        this.clickAction = new LoggingClickDecorator(
                new ClickActionImpl(),
                logger);

    }

    /**
     * Opens the specified URL in the browser, maximizes the window, and logs the
     * action.
     * @param URL The URL to navigate to.
     * @return The current BasePage instance for method chaining.
     */
    public BasePage openPage(String URL) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(URL);
        driver.manage().window().maximize();
        logger.info("Page opened");
        return this;
    }

    /**
     * Clicks on the specified WebElement after ensuring it is visible and
     * clickable.
     * Uses JavaScript click to handle cases where standard click is blocked.
     * @param element The WebElement to click.
     * @return The current BasePage instance for method chaining.
     */
    public BasePage clickElement(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        clickAction.click(element);
        return this;
    }

    /**
     * Clicks on the specified WebElement after ensuring it is visible and clickable,
     * scrolls it into view, and waits for another element to become visible.
     * Uses JavaScript click to handle cases where standard is blocked.
     * @param elementToClick The WebElement to click.
     * @param elementToWaitFor The WebElement to wait for visibility after clicking.
     * @return The current BasePage instance for method chaining.
     */
    public BasePage clickElement(WebElement elementToClick, WebElement elementToWaitFor) {
        wait.until(ExpectedConditions.visibilityOf(elementToClick));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elementToClick);
        wait.until(ExpectedConditions.elementToBeClickable(elementToClick));
        clickAction.click(elementToClick);
        wait.until(ExpectedConditions.visibilityOf(elementToWaitFor));
        return this;
    }

    /**
     * Inputs the specified string data into the given WebElement after ensuring it
     * is visible.
     * @param element The WebElement to input data into.
     * @param data The string data input to the element.
     * @return The current BasePage instance for method chaining.
     */
    public BasePage inputString(WebElement element, String data) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.sendKeys(data);
        logger.info("Data sent to Input element");
        return this;
    }

    /**
     * Switches to a new opened tab to return its URL.
     * Waits for a new tab to be available before switching.
     * @return The URL of the new tab, or null if no new tab is found.
     */
    public String switchToNewTabAndGetUrl() {
        String originalTab = driver.getWindowHandle();
        wait.until(driver -> driver.getWindowHandles().size() > 1);
        for (String tab : driver.getWindowHandles()) {
            if (!tab.equals(originalTab)) {
                driver.switchTo().window(tab);
                return driver.getCurrentUrl();
            }
        }
        logger.warn("WebDriver is switching to a new tab");
        return null;
    }

    /**
     * Returns the visible text from the specified WebElement after ensuring it is visible.
     * @param webElement The WebElement to get text from.
     * @return The text content of the WebElement.
     */
    public String getText(WebElement webElement) {
        wait.until(ExpectedConditions.visibilityOf(webElement));
        return webElement.getText();
    }

    /**
     * Initializes the WebDriverWait with a timeout of 10 seconds.
     * @return The current BasePage instance for method chaining.
     */
    private BasePage initWait() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        logger.info("Wait initialized");
        return this;
    }

}
