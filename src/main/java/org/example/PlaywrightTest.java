package org.example;

import com.microsoft.playwright.*;

public class PlaywrightTest {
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

    public void clickOnLogo(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        Locator logoButton = page.locator("#header > div > a > img.large");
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


    public void testAccount(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        Locator accountButton = page.locator("#header > div > div.skip-links > div > a > span.label");
        accountButton.click();
        page.close();
    }

    public void testSearch(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        Locator searchField = page.locator("#search");
        searchField.clear();
        searchField.fill("woman");
        Locator submitButton = page.locator("#search_mini_form > div.input-box > button");
        submitButton.click();
        page.close();
    }

    public void testNewProductList(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        Locator gridNewProduct = page.locator("body > div > div > div.main-container.col1-layout > div > div > div.std > div.widget.widget-new-products > div.widget-products > ul > li");
        System.out.println(gridNewProduct.count());
        page.close();
    }

    public void testAddProductToCart(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        Locator womenLocator = page.locator("#nav > ol > li.level0.nav-1.first.parent > a");
        womenLocator.click();
        Locator dressesAndSkirtsButton = page.locator("#nav > ol > li.level0.nav-1.first.parent.menu-active > ul > li.level1.nav-1-4.last > a");
        dressesAndSkirtsButton.click();
        Locator productToAdd = page.locator("#product-collection-image-422");
        productToAdd.click();
        Locator color = page.locator("#swatch17 > span.swatch-label > img");
        color.click();
        Locator size = page.locator("#swatch76 > span.swatch-label");
        size.click();
        Locator qty = page.locator("#qty");
        qty.clear();
        qty.fill("2");
        Locator addToCart = page.locator("#product_addtocart_form > div.product-shop > div.product-options-bottom > div.add-to-cart > div.add-to-cart-buttons > button > span > span");
        addToCart.click();
        page.close();
    }

    public void testRemoveProductFromCart(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        Locator womenLocator = page.locator("#nav > ol > li.level0.nav-1.first.parent > a");
        womenLocator.click();
        Locator dressesAndSkirtsButton = page.locator("#nav > ol > li.level0.nav-1.first.parent.menu-active > ul > li.level1.nav-1-4.last > a");
        dressesAndSkirtsButton.click();
        Locator productToAdd = page.locator("#product-collection-image-422");
        productToAdd.click();
        Locator color = page.locator("#swatch17 > span.swatch-label > img");
        color.click();
        Locator size = page.locator("#swatch76 > span.swatch-label");
        size.click();
        Locator qty = page.locator("#qty");
        qty.clear();
        qty.fill("2");
        Locator addToCart = page.locator("#product_addtocart_form > div.product-shop > div.product-options-bottom > div.add-to-cart > div.add-to-cart-buttons > button > span > span");
        addToCart.click();

        page.navigate("http://qa3magento.dev.evozon.com/");
        womenLocator.click();
       // Locator dressesAndSkirtsButton = page.locator("#nav > ol > li.level0.nav-1.first.parent.menu-active > ul > li.level1.nav-1-4.last > a");
        dressesAndSkirtsButton.click();
        Locator secondProductToAdd = page.locator("body > div > div > div.main-container.col3-layout > div > div.col-wrapper > div.col-main > div.category-products > ul > li:nth-child(5) > div > div.actions > button");
        secondProductToAdd.click();

        Locator removeButton = page.locator("#shopping-cart-table > tbody > tr.first.odd > td.a-center.product-cart-remove.last > a");
        removeButton.click();


        page.close();
    }

    public void testNavigation(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        Locator saleLocator = page.locator("#nav > ol > li.level0.nav-5.parent > a");
        saleLocator.click();
        Locator womenSaleLocator = page.locator("#nav > ol > li.level0.nav-5.parent.menu-active > ul > li.level1.nav-5-1.first > a");
        womenSaleLocator.click();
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

            PlaywrightTest playwrightTest = new PlaywrightTest();
            //playwrightTest.goToMadisonSite(browser);
            //playwrightTest.getTitle(browser);
            //playwrightTest.getCurrentUrl(browser);
            //playwrightTest.clickOnLogo(browser);
            //playwrightTest.navigateToADifferentPage(browser);
            //playwrightTest.navigateBack(browser);
            //playwrightTest.navigateForward(browser);
            //playwrightTest.refreshPage(browser);
            //playwrightTest.quitPage(browser);
            //playwrightTest.testAccount(browser);
            //playwrightTest.testSearch(browser);
            //playwrightTest.testNewProductList(browser);
            //playwrightTest.testNavigation(browser);
            //playwrightTest.testAddProductToCart(browser);
            //playwrightTest.testRemoveProductFromCart(browser);
            playwrightTest.test(browser);
        }
    }
}
