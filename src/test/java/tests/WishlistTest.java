package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;
import org.example.pages.Homepage;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class WishlistTest extends BaseTest{

    @Test
    public void addToWishlistTest(){
        loginPage.navigate();
        loginPage.login("client3@gmail.com", "parola123");

        homepage.navigateToHomepage();
        headerPage.navigateToDressesAndSkirts();

        productPage.setAddRedDressProductAddToWishlist();
        assertThat(productPage.getSuccessMessage()).hasText(Pattern.compile("has been added to your wishlist."));
    }

    @Test
    public void addToCartFromWishlist(){
        loginPage.navigate();
        loginPage.login("client3@gmail.com", "parola123");
        wishlistPage.navigate();
        wishlistPage.clickAddToCart();
        assertThat(page).hasURL(Pattern.compile("/checkout/cart/"));
    }
}
