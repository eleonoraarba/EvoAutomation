package org.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class WishlistPage {
    Page page;
    private final Locator addToCartButton;
    private final Locator successMessage;

    public WishlistPage(Page page) {
        this.page = page;
        this.addToCartButton = page.locator(".cart-cell .button");
        this.successMessage = page.locator(".success-msg");
    }

    public void navigate(){
        page.navigate("http://qa3magento.dev.evozon.com/wishlist/");
    }

    public void clickAddToCart(){
        addToCartButton.click();
    }

    public Locator getSuccessMessage() {
        return successMessage;
    }
}
