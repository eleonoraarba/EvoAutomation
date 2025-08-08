package org.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ProductPage {
    Page page;
    private final Locator essexPencilSkirt;
    private final Locator essexPencilSkirtColor;
    private final Locator essexPencilSkirtSize;
    private final Locator quantityField;
    private final Locator addToCartButton;
    private final Locator successMessage;
    private final Locator redDressProduct;
    private final Locator redDressAddToWishlistButton;

    public ProductPage(Page page) {
        this.page = page;
        this.essexPencilSkirt = page.locator("#product-collection-image-422");
        this.essexPencilSkirtColor =  page.locator("[alt=Charcoal]");
        this.essexPencilSkirtSize = page.locator("#swatch76");
        this.quantityField = page.locator("#qty");
        this.addToCartButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to Cart"));
        this.successMessage = page.locator(".success-msg");
        this.redDressProduct = page.locator("[title='Red dress'] ~ .product-info .actions > button[title='Add to Cart']");
        this.redDressAddToWishlistButton = page.locator("[title='Red dress'] ~ .product-info .link-wishlist");
    }

    public void addToCartProductEssexPencilSkirt(String quantity){
        essexPencilSkirt.click();
        essexPencilSkirtColor.click();
        essexPencilSkirtSize.click();
        quantityField.clear();
        quantityField.fill(quantity);
        addToCartButton.click();
    }

    public Locator getSuccessMessage() {
        return successMessage;
    }

    public void addRedDressToCart(){
        redDressProduct.click();
    }

    public void setAddRedDressProductAddToWishlist(){
        redDressAddToWishlistButton.click();
    }
}
