package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Tum sayfa (Page Object) siniflarinin ortak atasi.
 * Bekleme stratejisi: yalnizca acik bekleme (WebDriverWait + ExpectedConditions).
 * Thread.sleep ve ortuk bekleme kullanilmaz.
 */
public abstract class BasePage {

    /** Test edilen site; -DbaseUrl=... ile degistirilebilir. */
    public static final String BASE_URL =
            System.getProperty("baseUrl", "https://the-internet.herokuapp.com");

    /** En uzun bekleme suresi. Dynamic Loading gibi gec yuklenen sayfalar icin genis tutuldu. */
    protected static final Duration BEKLEME = Duration.ofSeconds(15);

    /** Sitenin tum sayfalarinda ayni yerde cikan bildirim kutusu (yesil basari / kirmizi hata). */
    private static final By BILDIRIM = By.id("flash");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, BEKLEME);
    }

    protected void ac(String yol) {
        driver.get(BASE_URL + yol);
    }

    /** Oge gorunur olana kadar bekler ve ogeyi dondurur. */
    protected WebElement gorunur(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Ogelerin hepsi gorunur olana kadar bekler. */
    protected List<WebElement> hepsiGorunur(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    /** Oge tiklanabilir olana kadar bekler ve tiklar. */
    protected void tikla(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    /** Alani temizleyip metin yazar. */
    protected void yaz(By locator, String metin) {
        WebElement alan = gorunur(locator);
        alan.clear();
        alan.sendKeys(metin);
    }

    protected String metin(By locator) {
        return gorunur(locator).getText().trim();
    }

    /** Oge kaybolana (gizlenene ya da sayfadan silinene) kadar bekler. */
    protected void kaybolmasiniBekle(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /** Oge belirtilen sure icinde gorunur olursa true, olmazsa false. */
    protected boolean gorunurMu(By locator, Duration sure) {
        try {
            new WebDriverWait(driver, sure).until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Ogenin metni beklenen metni icerene kadar bekler; sure icinde olmazsa false. */
    protected boolean metinGelirMi(By locator, String beklenen) {
        try {
            wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, beklenen));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Su anda sayfada gorunur durumda mi? (beklemeden, anlik kontrol) */
    protected boolean simdiGorunuyorMu(By locator) {
        return driver.findElements(locator).stream().anyMatch(WebElement::isDisplayed);
    }

    public String adres() {
        return driver.getCurrentUrl();
    }

    public String baslik() {
        return driver.getTitle();
    }

    public String bildirim() {
        return metin(BILDIRIM);
    }
}
