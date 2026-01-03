package utils;

import java.io.File;
import java.io.IOException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestListener class that implements ITestListener to handle TestNG test events.
 * Specifically, it captures screenshots on test failures.
 */
public class TestListener implements ITestListener {
    /**
     * Called when a test method fails.
     * This method saves a screenshot of the failure.
     * @param iTestResult the result of the test method that failed
     */
    public void onTestFailure(ITestResult iTestResult) {
        saveScreenshot();
    }

    /**
     * Saves a screenshot of the current browser state to the target/screenshots directory.
     * The screenshot is named with the current timestamp.
     */
    private void saveScreenshot() {
        File screenCapture = ((TakesScreenshot) DriverManager
                .getDriver())
                .getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(screenCapture, new File(
                    "./target/screenshots/"
                            + getCurrentTimeAsString()
                            + ".png"));
            LoggerConfig.logger.info("Test failed, screenshot saved in: " + "./target/screenshots/"
                    + getCurrentTimeAsString()
                    + ".png");
        } catch (IOException e) {
            LoggerConfig.logger.error("Failed to save screenshot: " + e.getLocalizedMessage());
        }
    }

    /**
     * Returns the current time as a formatted string.
     * @return a string representing the current time in the format "uuuu-MM-dd_HH-mm-ss"
     */
    private String getCurrentTimeAsString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("uuuu-MM-dd_HH-mm-ss");
        return ZonedDateTime.now().format(formatter);
    }

}
