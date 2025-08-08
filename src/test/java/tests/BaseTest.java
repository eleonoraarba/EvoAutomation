package tests;

import com.microsoft.playwright.*;
import org.example.pages.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;


public class BaseTest {
        protected static Playwright playwright;
        protected static Browser browser;

        protected static BrowserContext context;
        protected static Page page;
        protected LoginPage loginPage;
        protected Homepage homepage;
        protected HeaderPage headerPage;
        protected WishlistPage wishlistPage;
        protected ProductPage productPage;
        protected CartPage cartPage;

        @BeforeAll
        public static void setupClass() {
            playwright = Playwright.create();
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
        }

        @AfterAll
        public static void teardownClass() {
            playwright.close();
        }

        @BeforeEach
        public void setupTest() {
            context = browser.newContext();
            page = context.newPage();
            loginPage = new LoginPage(page);
            homepage = new Homepage(page);
            headerPage = new HeaderPage(page);
            wishlistPage = new WishlistPage(page);
            productPage = new ProductPage(page);
            cartPage = new CartPage(page);
        }

        @AfterEach
        public void teardownTest() {
            page.close();
            context.close();
        }
}
