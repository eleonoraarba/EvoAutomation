package org.example;


import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class LocatorCorrect {
    public void goToMadisonSite(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
    }

    public void getTitle(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        System.out.println("Page title: " + page.title());
    }

    public void getCurrentUrl(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        System.out.println(page.url());

    }

    public void clickAccountOnLogo(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        //Locator logoButton = page.getByText("Account", new Page.GetByTextOptions().setExact(true)).last();
        //Locator logoButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Account"));
        Locator logoButton = page.locator("[data-target-element='#header-account']");
        logoButton.click();
        logoButton.isVisible();
    }

    public void navigateToADifferentPage(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/vip.html");
    }

    public void navigateForward(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        page.goForward();
    }

    public void refreshPage(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        page.reload();
    }

    public void quitPage(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        page.close();
    }

    public void testSearch(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        Locator searchField = page.locator("#search");
        searchField.clear();
        searchField.fill("woman");
        Locator submitButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search"));
        submitButton.click();
        page.close();
    }

    public void testNewProductList(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        Locator gridNewProduct = page.locator(".products-grid > li");
        System.out.println(gridNewProduct.count());
        page.close();
    }

    public void testAddProductToCart(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        Locator womenLocator = page.locator(".level0.nav-1");
        womenLocator.click();
        Locator dressesAndSkirtsButton = page.locator("[alt='Dresses & Skirts']");
        dressesAndSkirtsButton.click();
        Locator productToAdd = page.locator("#product-collection-image-422");
        productToAdd.click();
        Locator color = page.locator("[alt=Charcoal]");
        color.click();
        Locator size = page.locator("#swatch76");
        size.click();
        Locator qty = page.locator("#qty");
        qty.clear();
        qty.fill("2");
        Locator addToCart = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to Cart"));
        addToCart.click();
        page.close();
    }

    public void testNavigation(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        Locator saleLocator = page.locator(".level0.nav-5").getByText("Sale", new Locator.GetByTextOptions().setExact(true));
        saleLocator.click();
        Locator womenSaleLocator = page.locator(".products-grid .item.last .product-image[title='Racer Back Maxi Dress']");
        womenSaleLocator.click();
        page.close();
    }

    public void testRemoveProductFromCart(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        Locator womenLocator = page.locator(".level0.nav-1");
        womenLocator.click();
        Locator dressesAndSkirtsButton = page.locator("[alt='Dresses & Skirts']");
        dressesAndSkirtsButton.click();
        Locator productToAdd = page.locator("#product-collection-image-422");
        productToAdd.click();
        Locator color = page.locator("[alt=Charcoal]");
        color.click();
        Locator size = page.locator("#swatch76");
        size.click();
        Locator qty = page.locator("#qty");
        qty.clear();
        qty.fill("2");
        Locator addToCart = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to Cart"));
        addToCart.click();

        page.navigate("http://qa3magento.dev.evozon.com/");
        womenLocator.click();
        dressesAndSkirtsButton.click();
        Locator secondProductToAdd = page.locator("[title='Red dress'] ~ .product-info .actions > button[title='Add to Cart']");
        secondProductToAdd.click();

        Locator removeButton = page.locator("[title='Remove Item']").last();
        removeButton.click();
        page.close();
    }

    public void test(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/customer/account/login/");
        Locator saleLocator = page.locator("text=Login");
        saleLocator.click();

    }

    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));

            LocatorCorrect locatorCorrect = new LocatorCorrect();
            //locatorCorrect.clickAccountOnLogo(browser);
            //locatorCorrect.testSearch(browser);
            //locatorCorrect.testNewProductList(browser);
            // locatorCorrect.testAddProductToCart(browser);
            //locatorCorrect.testRemoveProductFromCart(browser);
            locatorCorrect.testNavigation(browser);
        }
    }
}
