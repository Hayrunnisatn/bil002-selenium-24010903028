package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Dinamik yukleme: /dynamic_loading/1 ve /dynamic_loading/2
 * Ornek 1: sonuc sayfada vardir ama gizlidir, Start'tan sonra gorunur olur.
 * Ornek 2: sonuc sayfada yoktur, Start'tan birkac saniye sonra olusturulur.
 */
public class DynamicLoadingPage extends BasePage {

    private static final By BASLAT = By.cssSelector("#start button");
    private static final By YUKLENIYOR = By.id("loading");
    private static final By SONUC = By.cssSelector("#finish h4");

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    public DynamicLoadingPage ac(int ornek) {
        ac("/dynamic_loading/" + ornek);
        gorunur(BASLAT);
        return this;
    }

    public void baslat() {
        tikla(BASLAT);
    }

    /** Beklemeden, o anki durumu soyler. */
    public boolean sonucSimdiGorunuyorMu() {
        return simdiGorunuyorMu(SONUC);
    }

    /** Sonuc metni gorunur olana kadar (en fazla 15 sn) bekler. */
    public String sonucMetni() {
        return metin(SONUC);
    }

    public boolean yukleniyorGostergesiKayboldu() {
        return !gorunurMu(YUKLENIYOR, Duration.ofMillis(500));
    }
}
