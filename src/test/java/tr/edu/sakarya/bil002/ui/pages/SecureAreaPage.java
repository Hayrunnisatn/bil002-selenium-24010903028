package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Basarili giristen sonra acilan guvenli alan: /secure */
public class SecureAreaPage extends BasePage {

    private static final By BASLIK = By.tagName("h2");
    private static final By CIKIS = By.cssSelector("a[href='/logout']");

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    /** Giris yapmadan adres cubuguna /secure yazmak gibi, sayfayi dogrudan acar. */
    public void dogrudanAc() {
        ac("/secure");
    }

    /** Adres /secure olana ve baslik gorunene kadar bekler. */
    public boolean acildiMi() {
        wait.until(ExpectedConditions.urlContains("/secure"));
        return gorunur(BASLIK).isDisplayed();
    }

    public String sayfaBasligi() {
        return metin(BASLIK);
    }

    public void cikisYap() {
        tikla(CIKIS);
    }
}
