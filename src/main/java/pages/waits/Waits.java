package pages.waits;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import utils.DriverManager;

public class Waits {
    private final Wait<WebDriver> wait;
    private WebDriver driver = DriverManager.getDriver();
    private Logger logger = LoggerFactory.getLogger(Waits.class); 

    public Waits() {
        this.wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
        logger.info("Explicit wait initialized");
    }

    public Waits(long millis) {
        this.wait = new FluentWait<>(DriverManager.getDriver()).withTimeout(Duration.ofMillis(10))
                .pollingEvery(Duration.ofMillis(millis));
        logger.info("Fluent wait initialized");
    }

    public WebElement waitForVisible(WebElement element) {
        logger.info("Waiting for element to be visile");
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement waitForClickable(WebElement element) {
        logger.info("Waiting for element to be clcikable");
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitForNewTab(){
        logger.info("Waiting for new tab to be opened");
       wait.until(driver -> this.driver.getWindowHandles().size() > 1);
    }
}
