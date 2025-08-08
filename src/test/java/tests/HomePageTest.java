package tests;

import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.Test;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


@UsePlaywright
public class HomePageTest extends BaseTest{

    @Test
    public void userCanSeePageTitle() {
        homepage.navigateToHomepage();
        String title = homepage.getTitle();
        System.out.println("Title is: " + title);
        assertThat(page).hasTitle(Pattern.compile("Madison"));
    }

    @Test
    public void testNewProductList(){
        homepage.navigateToHomepage();
        System.out.println(homepage.getGridNewProducts().count());
        assertThat(homepage.getGridNewProducts()).hasCount(5);
    }
}
