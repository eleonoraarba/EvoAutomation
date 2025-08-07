package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;
import pages.Homepage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest{

    @Test
    public void loginTest(){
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
    }

    @Test
    public void loginTestInvalidPassword(){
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
        password.fill("parola1235");

        Locator loginInButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
        assertThat(loginInButton).isVisible();
        loginInButton.click();

        assertThat(page.locator(".error-msg")).isVisible();
    }

    @Test
    public void loginTestEmptyPasswordAndEmail(){
        Homepage homepage = new Homepage(page);
        homepage.navigateToHomepage();

        Locator logoButton = page.locator("[data-target-element='#header-account']");
        assertThat(logoButton).isVisible();
        logoButton.click();

        Locator loginButton = page.getByTitle("Log In");
        assertThat(loginButton).isVisible();
        loginButton.click();

        Locator loginInButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
        assertThat(loginInButton).isVisible();
        loginInButton.click();

        assertThat(page.locator("#advice-required-entry-email")).isVisible();
    }
}
