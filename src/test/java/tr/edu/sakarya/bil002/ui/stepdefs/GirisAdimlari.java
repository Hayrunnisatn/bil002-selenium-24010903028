package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.ui.pages.LoginPage;
import tr.edu.sakarya.bil002.ui.pages.SecureAreaPage;
import tr.edu.sakarya.bil002.ui.support.DriverFactory;

/** giris.feature adimlari. Locator yoktur; yalnizca sayfa siniflarinin metotlari cagrilir. */
public class GirisAdimlari {

    private LoginPage girisSayfasi() {
        return new LoginPage(DriverFactory.driver());
    }

    private SecureAreaPage guvenliAlan() {
        return new SecureAreaPage(DriverFactory.driver());
    }

    @Given("giriş sayfasındayım")
    public void girisSayfasindayim() {
        girisSayfasi().ac();
    }

    @When("{string} kullanıcı adı ve {string} şifresiyle giriş yaparım")
    public void girisYaparim(String kullaniciAdi, String sifre) {
        girisSayfasi().girisYap(kullaniciAdi, sifre);
    }

    @When("güvenli alandan çıkış yaparım")
    public void guvenliAlandanCikisYaparim() {
        guvenliAlan().cikisYap();
    }

    @When("giriş yapmadan güvenli alan sayfasını açmaya çalışırım")
    public void girisYapmadanGuvenliAlaniAcmayaCalisirim() {
        guvenliAlan().dogrudanAc();
    }

    @Then("güvenli alan sayfasını görmeliyim")
    public void guvenliAlanSayfasiniGormeliyim() {
        SecureAreaPage sayfa = guvenliAlan();
        assertTrue(sayfa.acildiMi(), "Güvenli alan sayfası açılmadı");
        assertEquals("Secure Area", sayfa.sayfaBasligi());
    }

    @Then("giriş sayfasına dönmeliyim")
    public void girisSayfasinaDonmeliyim() {
        assertTrue(girisSayfasi().girisSayfasindaMi(), "Giriş sayfasına dönülmedi; adres: "
                + girisSayfasi().adres());
    }

    @Then("giriş sayfasında kalmalıyım")
    public void girisSayfasindaKalmaliyim() {
        assertTrue(girisSayfasi().girisSayfasindaMi(), "Giriş sayfasından çıkıldı; adres: "
                + girisSayfasi().adres());
    }

    @Then("{string} mesajını görmeliyim")
    public void mesajiniGormeliyim(String beklenenMesaj) {
        String mesaj = girisSayfasi().bildirim();
        assertTrue(mesaj.contains(beklenenMesaj),
                "Beklenen mesaj: '" + beklenenMesaj + "', gelen: '" + mesaj + "'");
    }
}
