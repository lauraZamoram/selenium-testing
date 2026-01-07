package pages.factory;

import pages.BasePage;

public abstract class PageObjectFactory {
    
    public abstract BasePage getPage(String type);
}
