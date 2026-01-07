package pages.factory;

import pages.BasePage;
import pages.YOPmailPage;
import utils.DriverManager;

public class EmailFactory extends PageObjectFactory implements PageTypes {

    public EmailFactory() {

    }

    @Override
    public BasePage getPage(String type) {
        switch (type) {
            case YOPMAIL: 
                return new YOPmailPage(DriverManager.getDriver());

            default:
                throw new IllegalArgumentException("Unknown page type: " + type);
        }
    }

}
