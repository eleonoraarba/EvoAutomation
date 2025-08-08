package org.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;


import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Homepage {
    private final Page page;
    private final Locator gridNewProducts;
    private final Locator message;

    public Homepage(Page page) {
        this.page = page;
        this.gridNewProducts = page.locator(".products-grid > li");
        this.message = page.locator(".col-main .note-msg");
    }

    public void navigateToHomepage(){
        page.navigate("http://qa3magento.dev.evozon.com/");
    }

    public String getTitle() {
        return page.title();
    }

    public Locator getGridNewProducts() {
        return gridNewProducts;
    }

    public Locator getMessage() {
        return message;
    }
}
