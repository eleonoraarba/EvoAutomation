package tests;

import org.junit.jupiter.api.Test;


import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest{

    @Test
    public void loginTestPom(){
        loginPage.navigate();
        loginPage.login("client3@gmail.com", "parola123");
        assertThat(page).hasURL(Pattern.compile("customer/account/"));
    }

    @Test
    public void loginTestInvalidPassword(){
        loginPage.navigate();
        loginPage.login("client3@gmail.com", "parola1234");
        assertThat(page.locator(".error-msg")).isVisible();
    }

    @Test
    public void loginTestEmptyPasswordAndEmail(){
        loginPage.navigate();
        loginPage.login("", "");
        assertThat(page.locator("#advice-required-entry-email")).isVisible();
    }
}
