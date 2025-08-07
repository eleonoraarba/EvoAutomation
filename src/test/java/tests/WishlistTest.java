package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;
import pages.Homepage;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class WishlistTest extends BaseTest{

    @Test
    public void addToWishlistTest(){
        Homepage homepage = new Homepage(page);
        homepage.navigateToHomepage();

        Locator logoButton = page.locator("[data-target-element='#header-account']");
        assertThat(logoButton).isVisible();
        logoButton.click();

        Locator loginButton = page.getByTitle("Log In");
        assertThat(loginButton).isVisible();
        loginButton.click();

        Locator emailLocator = page.locator("#email");
        assertThat(emailLocator).isVisible();
        emailLocator.fill("client3@gmail.com");

        Locator password = page.locator("#pass");
        assertThat(password).isVisible();
        password.fill("parola123");

        Locator loginInButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
        assertThat(loginInButton).isVisible();
        loginInButton.click();

        homepage.navigateToHomepage();


        Locator womenLocator = page.locator(".level0.nav-1");
        assertThat(womenLocator).isVisible();
        womenLocator.click();
        Locator dressesAndSkirtsButton = page.locator("[alt='Dresses & Skirts']");
        assertThat(dressesAndSkirtsButton).isVisible();
        dressesAndSkirtsButton.click();
        Locator productToAddWishList = page.locator("[title='Red dress'] ~ .product-info .link-wishlist");
        assertThat(productToAddWishList).isVisible();
        productToAddWishList.click();

        assertThat(page.locator(".success-msg")).hasText(Pattern.compile("has been added to your wishlist."));
    }
}
