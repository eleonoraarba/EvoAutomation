package tests;

import org.junit.jupiter.api.Test;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HeaderPageTest extends BaseTest{
    @Test
    public void searchForWomen(){
        homepage.navigateToHomepage();
        headerPage.searchFor("women");
        assertThat(page).hasURL(Pattern.compile("women"));
    }
    @Test
    public void searchInvalid(){
        homepage.navigateToHomepage();
        headerPage.searchFor("kk");
        assertThat(homepage.getMessage()).hasText(Pattern.compile("no results"));
    }
}
