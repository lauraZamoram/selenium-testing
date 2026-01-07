package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import data.ExpectedResults;
import data.InputFields;
import data.URLs;

import org.testng.Assert;

import pages.CalculatorPage;
import pages.YOPmailPage;
import utils.DriverManager;
import utils.TestListener;

@Listeners({TestListener.class})
public class YOPmailTest implements InputFields, URLs, ExpectedResults {
    private WebDriver driver;
    private YOPmailPage yopMailPage;

    /**
     * Sets up the test environment by initializing the WebDriver and opening the YOPmail page.
     * This method is executed before all test methods in the class.
     */
    @BeforeClass(alwaysRun = true)
    public void openPage() {
        driver = DriverManager.getDriver();
        yopMailPage = new YOPmailPage(driver);
        yopMailPage.openPage(YOPMAIL);
    }

    /**
     * Cleans up the test environment by quitting the WebDriver.
     * This method is executed after all test methods in the class.
     */
    @AfterClass(alwaysRun = true)
    public void closePage(){
        driver.quit();
    }

    /**
     * Tests entering the email name and verifies navigation to the user page.
     * This test checks that the email input functionality redirects to the correct URL.
     */
    @Test(priority = 1, groups = {"regression","smoke"})
    public void EnterEmailNameTest() {
        yopMailPage.enterEmailName(SENDER_EMAIL);
        Assert.assertTrue(driver.getCurrentUrl().equals(YOPMAIL_USER));
    }

    /**
     * Tests writing an email message using the estimated summary content.
     * This test verifies that the email composition functionality is working.
     */
    @Test(priority = 2, groups = {"regression","smoke"})
    public void writeMessageTest() {
        yopMailPage.writeEmail(CalculatorPage.ESTIMATED_SUMMARY);
    }

    /**
     * Tests sending an email and verifies the confirmation message.
     * This test ensures that the email sending functionality works correctly and returns the expected result.
     */
    @Test(priority = 3, groups = {"regression","smoke"})
    public void sendEmailTest(){
        Assert.assertEquals(yopMailPage.sendEmail(), MESSAGE_AFTER_SENT_EMAIL);
    }
}
