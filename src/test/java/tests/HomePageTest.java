package tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.Test;
import pages.Homepage;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;


@UsePlaywright
public class HomePageTest extends BaseTest{

    @Test
    public void userCanSeePageTitle() {
        Homepage homepage = new Homepage(page);
        homepage.navigateToHomepage();
        String title = homepage.getTitle();
        System.out.println("Title is: " + title);
        assertThat(page).hasTitle(Pattern.compile("Madison"));
    }

    @Test
    public void searchForWomen(){
        Homepage homepage = new Homepage(page);
        homepage.navigateToHomepage();
        homepage.searchFor("women");
        assertThat(page).hasURL(Pattern.compile("women"));
    }

    @Test
    public void clickAccountOnLogo(){
        Homepage homepage = new Homepage(page);
        homepage.navigateToHomepage();

        Locator logoButton = page.locator("[data-target-element='#header-account']");
        assertThat(logoButton).isVisible();
        logoButton.click();
    }

    @Test
    public void testNewProductList(){
        Homepage homepage = new Homepage(page);
        homepage.navigateToHomepage();
        Locator gridNewProduct = page.locator(".products-grid > li");
        System.out.println(gridNewProduct.count());
        assertThat(gridNewProduct).hasCount(5);
    }
}
