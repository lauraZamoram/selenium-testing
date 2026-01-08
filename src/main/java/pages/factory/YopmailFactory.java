package pages.factory;

import pages.YOPmailPage;
import utils.DriverManager;

public class YopmailFactory implements PageObjectFactory<YOPmailPage> {

    @Override
    public YOPmailPage getPage() {

        return new YOPmailPage(DriverManager.getDriver());

    }

}
