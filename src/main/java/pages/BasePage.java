package pages;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.PageFactory;
import utils.LoggerConfig;

/**
 * Abstract base class for page objects in Selenium WebDriver tests.
 * Provides common functionality for interacting with web elements,
 * such as clicking, inputting text, and waiting for elements.
 */
public abstract class BasePage {

    private WebDriverWait wait;
    public WebDriver driver;

    /**
     * Constructor for BasePage.
     * Initializes the WebDriver instance, sets up PageFactory for element initialization,
     * and initializes the WebDriverWait.
     *
     * @param driver The WebDriver instance to be used for browser interactions.
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        initWait();
    }

    /**
     * Opens the specified URL in the browser, maximizes the window, and logs the action.
     *
     * @param URL The URL to navigate to.
     * @return The current BasePage instance for method chaining.
     */
    public BasePage openPage(String URL) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(URL);
        driver.manage().window().maximize();
        LoggerConfig.logger.info("Page opened");
        return this;
    }

    /**
     * Clicks on the specified WebElement after ensuring it is visible and clickable.
     * Uses JavaScript click to handle cases where standard click might be blocked.
     *
     * @param element The WebElement to click.
     * @return The current BasePage instance for method chaining.
     */
    public BasePage clickElement(WebElement element) {
        // Wait for the element to be visible
        wait.until(ExpectedConditions.visibilityOf(element));

        // Wait for the element to be clickable
        wait.until(ExpectedConditions.elementToBeClickable(element));

        // Click using JavaScript if standard click is blocked
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

        LoggerConfig.logger.info("Element clicked");
        return this;
    }

    /**
     * Clicks on the specified WebElement after ensuring it is visible and clickable,
     * scrolls it into view, and waits for another element to become visible.
     * Uses JavaScript click to handle cases where standard click might be blocked.
     *
     * @param elementToClick The WebElement to click.
     * @param elementToWaitFor The WebElement to wait for visibility after clicking.
     * @return The current BasePage instance for method chaining.
     */
    public BasePage clickElement(WebElement elementToClick, WebElement elementToWaitFor) {
        // Wait for the element to be visible
        wait.until(ExpectedConditions.visibilityOf(elementToClick));

        // Scroll the element into view using JavaScript
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elementToClick);

        // Wait for the element to be clickable
        wait.until(ExpectedConditions.elementToBeClickable(elementToClick));

        // Click using JavaScript if standard click is blocked
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", elementToClick);
        wait.until(ExpectedConditions.visibilityOf(elementToWaitFor));

        LoggerConfig.logger.info("Element clicked with wait for another element");
        return this;
    }

    /**
     * Inputs the specified string data into the given WebElement after ensuring it is visible.
     *
     * @param element The WebElement to input data into.
     * @param data The string data to send to the element.
     * @return The current BasePage instance for method chaining.
     */
    public BasePage inputString(WebElement element, String data) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.sendKeys(data);
        LoggerConfig.logger.info("Data sent to Input element");
        return this;
    }

    /**
     * Switches to a newly opened tab and returns its URL.
     * Waits for a new tab to be available before switching.
     *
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
        LoggerConfig.logger.warn("WebDriver is switching to a new tab");
        return null;
    }

    /**
     * Retrieves the visible text from the specified WebElement after ensuring it is visible.
     *
     * @param webElement The WebElement to get text from.
     * @return The text content of the WebElement.
     */
    public String getText(WebElement webElement){
        wait.until(ExpectedConditions.visibilityOf(webElement));
        return webElement.getText();
    }

    /**
     * Initializes the WebDriverWait with a timeout of 10 seconds.
     * This method is called during object construction.
     *
     * @return The current BasePage instance for method chaining.
     */
    private BasePage initWait() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        LoggerConfig.logger.info("Wait initialized");
        return this;
    }

}
