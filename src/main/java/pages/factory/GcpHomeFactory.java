package pages.factory;

import pages.HomePage;
import utils.DriverManager;

public class GcpHomeFactory implements PageObjectFactory<HomePage>{

    @Override
    public HomePage getPage() {
        return new HomePage(DriverManager.getDriver());
    }
    
}
