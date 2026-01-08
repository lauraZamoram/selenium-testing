package pages.factory;

import pages.BasePage;

public class PageObjectFactoryService <T extends BasePage> {
    private PageObjectFactory<T> pageObjectFactory;

    public PageObjectFactoryService(PageObjectFactory<T> pageObjectFactory){
        this.pageObjectFactory = pageObjectFactory;
    }

    public T getPage(){
        return pageObjectFactory.getPage();
    }
}
