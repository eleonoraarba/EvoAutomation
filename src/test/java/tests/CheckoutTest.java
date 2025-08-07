package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;
import pages.Homepage;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckoutTest extends BaseTest{
    @Test
    public void checkoutButtonTest(){
        Homepage homepage = new Homepage(page);
        homepage.navigateToHomepage();

        Locator womenLocator = page.locator(".level0.nav-1");
        womenLocator.click();
        Locator dressesAndSkirtsButton = page.locator("[alt='Dresses & Skirts']");
        assertThat(dressesAndSkirtsButton).isVisible();
        dressesAndSkirtsButton.click();
        Locator productToAdd = page.locator("#product-collection-image-422");
        assertThat(productToAdd).isVisible();
        productToAdd.click();
        Locator color = page.locator("[alt=Charcoal]");
        assertThat(color).isVisible();
        color.click();
        Locator size = page.locator("#swatch76");
        assertThat(size).isVisible();
        size.click();
        Locator qty = page.locator("#qty");
        assertThat(qty).isVisible();
        qty.clear();
        qty.fill("2");
        Locator addToCart = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to Cart"));
        addToCart.click();
        assertThat(page.locator(".success-msg")).hasText(Pattern.compile("added to your shopping cart"));
        assertThat(page).hasURL(Pattern.compile("cart"));

        Locator checkoutButton = page.locator(".checkout-types.top .btn-proceed-checkout");
        checkoutButton.click();
        assertThat(page).hasURL(Pattern.compile("checkout"));
    }
}
