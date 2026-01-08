package utils.decorators;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import utils.DriverManager;

public class ClickActionImpl implements ClickAction {

   
    @Override
    public void click(WebElement element) {
        ((JavascriptExecutor) DriverManager.getDriver())
                .executeScript("arguments[0].click();", element);
    }
}
