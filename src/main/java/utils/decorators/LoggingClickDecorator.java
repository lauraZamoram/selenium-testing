package utils.decorators;

import org.openqa.selenium.WebElement;
import org.slf4j.Logger;

public class LoggingClickDecorator extends ClickActionDecorator {

    private final Logger logger;

    public LoggingClickDecorator(ClickAction action, Logger logger) {
        super(action);
        this.logger = logger;
    }

    @Override
    public void click(WebElement element) {
        logger.info("Clicking element: {}", element.getText());
        super.click(element);
        logger.info("Element clicked successfully");
    }
}
