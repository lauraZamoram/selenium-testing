package pages.factory;

import pages.BasePage;
import pages.CalculatorPage;
import pages.HomePage;
import utils.DriverManager;


public class GcpFactory extends PageObjectFactory implements PageTypes{

    public GcpFactory(){

    }

    @Override
    public BasePage getPage(String type) {
        switch (type) {
            case GCP_HOME:
                return new HomePage(DriverManager.getDriver());

            case GCP_CALCULATOR: 
                return new CalculatorPage(DriverManager.getDriver());

            default:
                throw new IllegalArgumentException("Unknown page type: " + type);
        }
    }
    
}
