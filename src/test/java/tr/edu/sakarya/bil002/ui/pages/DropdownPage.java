package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

/** Acilir menu: /dropdown */
public class DropdownPage extends BasePage {

    private static final By MENU = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        super(driver);
    }

    public DropdownPage ac() {
        ac("/dropdown");
        gorunur(MENU);
        return this;
    }

    public void sec(String secenek) {
        new Select(gorunur(MENU)).selectByVisibleText(secenek);
    }

    public String seciliSecenek() {
        return new Select(gorunur(MENU)).getFirstSelectedOption().getText().trim();
    }
}
