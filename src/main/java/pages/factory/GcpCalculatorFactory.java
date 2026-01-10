package pages.factory;

import pages.CalculatorPage;
import utils.DriverManager;

public class GcpCalculatorFactory implements PageObjectFactory<CalculatorPage>{

    @Override
    public CalculatorPage getPage() {
        return new CalculatorPage(DriverManager.getDriver());
    } 
    
}
