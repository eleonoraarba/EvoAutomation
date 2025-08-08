package org.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {
    Page page;
    private final Locator passwordInput;
    private final Locator emailInput;
    private final Locator loginButton;

    public LoginPage(Page page) {
        this.page = page;
        this.emailInput = page.locator("#email");
        this.passwordInput = page.locator("#pass");
        this.loginButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));;
    }

    public void navigate(){
        page.navigate("http://qa3magento.dev.evozon.com/customer/account/login/");
    }

    public void login(String email, String password){
        emailInput.fill(email);
        passwordInput.fill(password);
        loginButton.click();
    }
}
