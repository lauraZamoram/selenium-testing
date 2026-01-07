package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class for managing WebDriver instances.
 * Uses a singleton pattern to initialize and return WebDriver 
 * based on the browser specified in system property.
 */
public class DriverManager {
    private static WebDriver driver;
    private static Logger logger =  LoggerFactory.getLogger(DriverManager.class);

    private DriverManager(){}

    /**
     * Returns the WebDriver instance.
     * Initializes if necessary based on the browser system property.
     * @return The WebDriver instance for the specified browser.
     */
    public static WebDriver getDriver() {
        if (driver==null) {
            switch (System.getProperty("browser","edge")) {
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    driver = new FirefoxDriver();
                    logger.info("Firefox WebDriver is used");
                    break;

                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    driver =  new ChromeDriver();
                    logger.info("Chrome WebDriver is used");
                    break;

                case "edge":
                    WebDriverManager.edgedriver().setup();
                    driver = new EdgeDriver();
                    logger.info("Edge WebDriver is used");
                    break;

                default:
                    break;
            }
        }
        logger.info("Driver has been requested");
        return driver;
    }
}
