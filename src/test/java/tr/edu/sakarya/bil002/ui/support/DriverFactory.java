package tr.edu.sakarya.bil002.ui.support;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Chrome tarayicisini acip kapatan yardimci sinif.
 * Surucu (chromedriver) Selenium Manager tarafindan otomatik indirilir.
 * -Dheadless=true verilirse tarayici penceresi acilmadan calisir (CI icin).
 */
public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static void baslat() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1366,900", "--disable-notifications", "--lang=en-US");
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        }
        WebDriver driver = new ChromeDriver(options);
        // Ortuk (implicit) bekleme kullanilmaz; tum beklemeler BasePage'teki WebDriverWait ile yapilir.
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        DRIVER.set(driver);
    }

    public static WebDriver driver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("Tarayici baslatilmamis (Hooks @Before calismadi mi?)");
        }
        return driver;
    }

    public static boolean acikMi() {
        return DRIVER.get() != null;
    }

    public static void kapat() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
