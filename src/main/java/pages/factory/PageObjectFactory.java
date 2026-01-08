package pages.factory;

import pages.BasePage;

public interface PageObjectFactory <T extends BasePage>{
    T getPage();
}
