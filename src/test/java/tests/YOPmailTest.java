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
import pages.factory.PageTypes;
import pages.CalculatorPage;
import pages.YOPmailPage;
import pages.factory.EmailFactory;
import utils.DriverManager;
import utils.TestListener;

@Listeners({TestListener.class})
public class YOPmailTest implements InputFields, URLs, ExpectedResults, PageTypes {
    private static final EmailFactory emailfactory =  new EmailFactory();
    private WebDriver driver;
    private YOPmailPage yopMailPage;

    @BeforeClass(alwaysRun = true)
    public void openPage() {
        driver = DriverManager.getDriver();
        yopMailPage = (YOPmailPage) emailfactory.getPage(YOPMAIL);
        yopMailPage.openPage(YOPMAIL_URL);
    }

    @AfterClass(alwaysRun = true)
    public void closePage(){
        driver.quit();
    }

    @Test(priority = 1, groups = {"regression","smoke"})
    public void EnterEmailNameTest() {
        yopMailPage.enterEmailName(SENDER_EMAIL);
        Assert.assertTrue(driver.getCurrentUrl().equals(YOPMAIL_USER));
    }

    @Test(priority = 2, groups = {"regression","smoke"})
    public void writeMessageTest() {
        yopMailPage.writeEmail(CalculatorPage.ESTIMATED_SUMMARY);
    }

    @Test(priority = 3, groups = {"regression","smoke"})
    public void sendEmailTest(){
        Assert.assertEquals(yopMailPage.sendEmail(), MESSAGE_AFTER_SENT_EMAIL);
    }
}
