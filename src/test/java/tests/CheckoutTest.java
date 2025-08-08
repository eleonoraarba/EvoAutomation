package tests;

import org.junit.jupiter.api.Test;
import java.util.regex.Pattern;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckoutTest extends BaseTest{
    @Test
    public void checkoutButtonTest(){
        homepage.navigateToHomepage();
        headerPage.navigateToDressesAndSkirts();
        productPage.addToCartProductEssexPencilSkirt("2");
        cartPage.goToCheckout();
        assertThat(page).hasURL(Pattern.compile("checkout"));
    }
}
