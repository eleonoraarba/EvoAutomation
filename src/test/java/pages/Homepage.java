package pages;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Homepage {
    private final Page page;

    public Homepage(Page page) {
        this.page = page;
    }

    public void navigateToHomepage(){
        page.navigate("http://qa3magento.dev.evozon.com/");
    }

    public String getTitle() {
        return page.title();
    }

    public void searchFor(String keyword) {
        Locator searchField = page.locator("#search");
        searchField.clear();
        searchField.fill(keyword);
        Locator submitButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search"));
        submitButton.click();
    }

    public void navigateForward(){
        page.goForward();
    }

    public void refreshPage(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        page.reload();
    }

    public void quitPage(Browser browser){
        Page page = browser.newPage();
        page.navigate("http://qa3magento.dev.evozon.com/");
        page.close();
    }


}
