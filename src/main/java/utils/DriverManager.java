package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Utility class for managing WebDriver instances.
 * Provides a singleton pattern to initialize and retrieve WebDriver based on the browser system property.
 */
public class DriverManager {
    private static WebDriver driver;

    /**
     * Private constructor to prevent instantiation of the utility class.
     */
    private DriverManager(){}

    /**
     * Retrieves the WebDriver instance, initializing it if necessary based on the browser system property.
     * Supported browsers: firefox, chrome, edge (default).
     *
     * @return The WebDriver instance for the specified browser.
     */
    public static WebDriver getDriver(){
        if (driver==null) {
            switch (System.getProperty("browser","edge")) {
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    driver = new FirefoxDriver();
                    LoggerConfig.logger.info("Firefox WebDriver is used");
                    break;

                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    driver =  new ChromeDriver();
                    LoggerConfig.logger.info("Chrome WebDriver is used");
                    break;

                case "edge":
                    WebDriverManager.edgedriver().setup();
                    driver = new EdgeDriver();
                    LoggerConfig.logger.info("Edge WebDriver is used");
                    break;

                default:
                    break;
            }
        }
        LoggerConfig.logger.info("Driver has been requested");
        return driver;
    }
}
