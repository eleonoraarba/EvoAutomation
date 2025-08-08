package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;
import org.example.pages.Homepage;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CartTest extends BaseTest{

    @Test
    public void testAddProductToCart(){
            homepage.navigateToHomepage();
            headerPage.navigateToDressesAndSkirts();
            productPage.addToCartProductEssexPencilSkirt("2");

            assertThat(productPage.getSuccessMessage()).hasText(Pattern.compile("added to your shopping cart"));
            assertThat(page).hasURL(Pattern.compile("cart"));
    }
        @Test
        public void testRemoveProductFromCart(){
                homepage.navigateToHomepage();
                headerPage.navigateToDressesAndSkirts();
                productPage.addToCartProductEssexPencilSkirt("2");
                assertThat(productPage.getSuccessMessage()).hasText(Pattern.compile("added to your shopping cart"));
                assertThat(page).hasURL(Pattern.compile("cart"));

                homepage.navigateToHomepage();
                headerPage.navigateToDressesAndSkirts();
                productPage.addRedDressToCart();
                assertThat(page).hasURL(Pattern.compile("cart"));
                assertThat(cartPage.getCartList()).hasCount(2);

                cartPage.removeProduct();
                assertThat(cartPage.getCartList()).hasCount(1);
        }
}
