package org.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CartPage {
    Page page;
    private final Locator cartList;
    private final Locator removeButtonLast;
    private final Locator checkoutButton;


    public CartPage(Page page) {
        this.page = page;
        this.cartList = page.locator(".product-cart-info .product-name");
        this.removeButtonLast = page.locator("[title='Remove Item']").last();
        this.checkoutButton = page.locator(".checkout-types.top .btn-proceed-checkout");
    }

    public Locator getCartList() {
        return cartList;
    }

    public void removeProduct(){
        removeButtonLast.click();
    }
    public void goToCheckout(){
        checkoutButton.click();
    }
}
