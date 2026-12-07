package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Onay kutulari: /checkboxes (iki kutu; varsayilan olarak 1. bos, 2. isaretli) */
public class CheckboxesPage extends BasePage {

    private static final By KUTULAR = By.cssSelector("#checkboxes input[type='checkbox']");

    public CheckboxesPage(WebDriver driver) {
        super(driver);
    }

    public CheckboxesPage ac() {
        ac("/checkboxes");
        hepsiGorunur(KUTULAR);
        return this;
    }

    /** sira: 1'den baslar. */
    private WebElement kutu(int sira) {
        return hepsiGorunur(KUTULAR).get(sira - 1);
    }

    public boolean isaretliMi(int sira) {
        return kutu(sira).isSelected();
    }

    public void isaretle(int sira) {
        if (!isaretliMi(sira)) {
            kutu(sira).click();
        }
    }

    public void isaretiKaldir(int sira) {
        if (isaretliMi(sira)) {
            kutu(sira).click();
        }
    }

    public int kutuSayisi() {
        return hepsiGorunur(KUTULAR).size();
    }
}
