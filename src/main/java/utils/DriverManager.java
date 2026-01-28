package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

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
            String environment = System.getProperty("environment");

            switch (System.getProperty("browser","edge")) {
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    if (environment.equals("qa")) {
                        firefoxOptions.addArguments("-headless");
                    }
                    driver = new FirefoxDriver(firefoxOptions);
                    logger.info("Firefox WebDriver is used");
                    break;

                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions chromeOptions = new ChromeOptions();
                    if (environment.equals("qa")) {
                        chromeOptions.addArguments("-headless");
                    }
                    driver =  new ChromeDriver(chromeOptions);
                    logger.info("Chrome WebDriver is used");
                    break;

                case "edge":
                    WebDriverManager.edgedriver().setup();
                    EdgeOptions edgeOptions = new EdgeOptions();
                    if (environment.equals("qa")) {
                        edgeOptions.addArguments("-headless");
                    }
                    driver = new EdgeDriver(edgeOptions);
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
