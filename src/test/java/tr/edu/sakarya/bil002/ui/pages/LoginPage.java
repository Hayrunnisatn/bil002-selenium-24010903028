package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Giris sayfasi: https://the-internet.herokuapp.com/login */
public class LoginPage extends BasePage {

    private static final By KULLANICI_ADI = By.id("username");
    private static final By SIFRE = By.id("password");
    private static final By GIRIS_BUTONU = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage ac() {
        ac("/login");
        gorunur(KULLANICI_ADI);
        return this;
    }

    public void girisYap(String kullaniciAdi, String sifre) {
        yaz(KULLANICI_ADI, kullaniciAdi);
        yaz(SIFRE, sifre);
        tikla(GIRIS_BUTONU);
    }

    /** Adres /login olana ve giris formu gorunene kadar bekler. */
    public boolean girisSayfasindaMi() {
        wait.until(ExpectedConditions.urlContains("/login"));
        return gorunur(KULLANICI_ADI).isDisplayed();
    }
}
