package tests;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.Assert;

import pages.YOPmailPage;
import utils.DriverManager;
import utils.URLs;
import utils.InputFields;
import utils.TestListener;

@Listeners({TestListener.class})
public class YOPmailTest {
    private WebDriver driver;
    private YOPmailPage yopMailPage;

    @BeforeClass
    public void openPage(){
        driver = DriverManager.getDriver();
        yopMailPage = new YOPmailPage(driver);
        yopMailPage.openPage(URLs.YOPMAIL);
    }


    @Test(priority = 1)
    public void EnterEmailNameTest(){
        yopMailPage.enterEmailName(InputFields.SENDER_EMAIL);
        Assert.assertTrue(driver.getCurrentUrl().equals(URLs.YOPMAIL_USER));
    }

    @Test(priority = 2)
    public void writeMessageTest(){
        yopMailPage.writeEmail(URLs.ESTIMATED_SUMMARY);
    }
}
