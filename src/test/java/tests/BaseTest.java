package tests;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;


public class BaseTest {
        protected static Playwright playwright;
        protected static Browser browser;
        protected static BrowserContext context;
        protected static Page page;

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
        }

        @AfterEach
        public void teardownTest() {
            page.close();
            context.close();
        }
}
