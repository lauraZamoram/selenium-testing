package utils.decorators;

import org.openqa.selenium.WebElement;

public abstract class ClickActionDecorator implements ClickAction {

    protected final ClickAction action;

    protected ClickActionDecorator(ClickAction action) {
        this.action = action;
    }

    @Override
    public void click(WebElement element) {
        action.click(element);
    }
}
