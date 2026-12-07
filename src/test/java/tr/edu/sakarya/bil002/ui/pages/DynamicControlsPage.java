package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Dinamik kontroller: /dynamic_controls
 * Ustte onay kutusu (Remove / Add), altta metin kutusu (Enable / Disable).
 * Her islem sunucuya gidip birkac saniye surer; sonuc mesaji gelene kadar beklenir.
 */
public class DynamicControlsPage extends BasePage {

    private static final By ONAY_KUTUSU = By.cssSelector("#checkbox-example input[type='checkbox']");
    private static final By ONAY_BUTONU = By.cssSelector("#checkbox-example button");
    private static final By ONAY_MESAJI = By.cssSelector("#checkbox-example #message");

    private static final By METIN_KUTUSU = By.cssSelector("#input-example input[type='text']");
    private static final By METIN_BUTONU = By.cssSelector("#input-example button");
    private static final By METIN_MESAJI = By.cssSelector("#input-example #message");

    public DynamicControlsPage(WebDriver driver) {
        super(driver);
    }

    public DynamicControlsPage ac() {
        ac("/dynamic_controls");
        gorunur(ONAY_BUTONU);
        return this;
    }

    /** Remove'a basar ve onay kutusu sayfadan silinene kadar bekler. */
    public void onayKutusunuKaldir() {
        tikla(ONAY_BUTONU);
        kaybolmasiniBekle(ONAY_KUTUSU);
    }

    /** Add'e basar ve onay kutusu yeniden gorunene kadar bekler. */
    public void onayKutusunuGeriEkle() {
        tikla(ONAY_BUTONU);
        gorunur(ONAY_KUTUSU);
    }

    public boolean onayKutusuSayfadaMi() {
        return simdiGorunuyorMu(ONAY_KUTUSU);
    }

    public boolean onayMesajiGelirMi(String beklenen) {
        return metinGelirMi(ONAY_MESAJI, beklenen);
    }

    public boolean metinKutusuEtkinMi() {
        return gorunur(METIN_KUTUSU).isEnabled();
    }

    /** Enable'a basar ve metin kutusu yazilabilir olana kadar bekler. */
    public void metinKutusunuEtkinlestir() {
        tikla(METIN_BUTONU);
        wait.until(ExpectedConditions.elementToBeClickable(METIN_KUTUSU));
    }

    public boolean metinMesajiGelirMi(String beklenen) {
        return metinGelirMi(METIN_MESAJI, beklenen);
    }

    public void metinKutusunaYaz(String metin) {
        yaz(METIN_KUTUSU, metin);
    }

    public String metinKutusundakiDeger() {
        return gorunur(METIN_KUTUSU).getDomProperty("value");
    }
}
