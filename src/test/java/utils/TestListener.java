package utils;

import java.io.File;
import java.io.IOException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestListener;
import org.testng.ITestResult;
import static utils.DriverManager.*;
import com.epam.reportportal.service.ReportPortal;

public class TestListener implements ITestListener{

    private static final Logger logger = LoggerFactory.getLogger(TestListener.class);
  
    public void onTestFailure(ITestResult result) {

    logger.error("Test Failed: {} - Error: {}", result.getName(), result.getThrowable().getMessage());

    if (getDriver() != null) {
        String screenshotPath = saveScreenshot(result.getName());
        logger.error("Screenshot saved in: " + screenshotPath);
        File file = new File(screenshotPath);
       
		ReportPortal.emitLog("Screenshot saved in Report Portal", "INFO", Calendar.getInstance().getTime(), file);
    }

    }

    private static String saveScreenshot(String testName) {
        String timestamp = ZonedDateTime.now().format(DateTimeFormatter.ofPattern("uuuu-MM-dd_HH-mm-ss"));

        String directory = "./target/screenshots/";
        File dir = new File(directory);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String screenshotName = testName + "_" + timestamp + ".png";
        File screenshotFile = new File(dir, screenshotName);

        try {
            File srcFile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile, screenshotFile);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Failed to save screenshot for test: " + testName);
        }

        return screenshotFile.getAbsolutePath();
    }

}
