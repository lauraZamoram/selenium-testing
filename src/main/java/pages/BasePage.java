package pages;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.PageFactory;
import utils.LoggerConfig;

public abstract class BasePage {

    
    private WebDriverWait wait;
    public WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        initWait();
    }

    public BasePage openPage(String URL) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(URL);
        driver.manage().window().maximize();
        LoggerConfig.logger.info("Page opened");
        return this;
    }

    public BasePage clickElement(WebElement element) {
        // Wait for the element to be visible
        wait.until(ExpectedConditions.visibilityOf(element));

        // Scroll the element into view using JavaScript
        // ((JavascriptExecutor)
        // driver).executeScript("arguments[0].scrollIntoView(true);", element);

        // Wait for the element to be clickable
        wait.until(ExpectedConditions.elementToBeClickable(element));

        // Click using JavaScript if standard click is blocked
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
         try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        LoggerConfig.logger.info("Element clicked");
        return this;
    }

    public BasePage clickListboxElement(WebElement element, WebElement elementToWaitFor) {
        // Wait for the element to be visible
        wait.until(ExpectedConditions.visibilityOf(element));

        // Scroll the element into view using JavaScript
        // ((JavascriptExecutor)
        // driver).executeScript("arguments[0].scrollIntoView(true);", element);

        // Wait for the element to be clickable
        wait.until(ExpectedConditions.elementToBeClickable(element));

        // Click using JavaScript if standard click is blocked
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        // Wait for dropdown open (ARIA-based)
        wait.until(ExpectedConditions.visibilityOf(elementToWaitFor) );
        LoggerConfig.logger.info("Listbox clicked");
        return this;
    }

    public BasePage clickElement(WebElement elementToClick, WebElement elementToWaitFor) {
        // Wait for the element to be visible
        wait.until(ExpectedConditions.visibilityOf(elementToClick));

        // Scroll the element into view using JavaScript
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elementToClick);

        // Wait for the element to be clickable
        wait.until(ExpectedConditions.elementToBeClickable(elementToClick));

        // Click using JavaScript if standard click is blocked
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", elementToClick);
        // wait.until(ExpectedConditions.visibilityOf(elementToWaitFor));
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        LoggerConfig.logger.info("Element clicked with wait for another element");
        return this;
    }

    public BasePage inputString(WebElement element, String data) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.sendKeys(data);
        LoggerConfig.logger.info("Data sent to Input element");
        return this;
    }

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


    private BasePage initWait() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        LoggerConfig.logger.info("Wait initialized");
        return this;
    }

}
