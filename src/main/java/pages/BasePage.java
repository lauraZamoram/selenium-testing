package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePage {
    private WebDriverWait wait;
    public WebDriver driver;
    private String URL = "https://cloud.google.com/";

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public BasePage openPage() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        initWait();
        driver.get(URL);        
        return this;
    }

    public BasePage clickElement(WebElement element) {
        
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
        return this;
    }

    public BasePage inputString(WebElement element, String data) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.sendKeys(data);
        return this;
    }

    private BasePage initWait(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return this;
    }


}
