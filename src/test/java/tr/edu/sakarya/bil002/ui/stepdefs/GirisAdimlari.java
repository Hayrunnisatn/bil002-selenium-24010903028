package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.ui.pages.LoginPage;
import tr.edu.sakarya.bil002.ui.pages.SecureAreaPage;
import tr.edu.sakarya.bil002.ui.support.DriverFactory;

public class GirisAdimlari {

    private LoginPage girisSayfasi;

    @Given("giriş sayfasındayım")
    public void girisSayfasindayim() {
        girisSayfasi = new LoginPage(DriverFactory.driver()).ac();
    }

    @When("{string} kullanıcı adı ve {string} şifresiyle giriş yaparım")
    public void girisYaparim(String kullaniciAdi, String sifre) {
        girisSayfasi.girisYap(kullaniciAdi, sifre);
    }

    @Then("güvenli alan sayfasını görmeliyim")
    public void guvenliAlanSayfasiniGormeliyim() {
        SecureAreaPage guvenliAlan = new SecureAreaPage(DriverFactory.driver());
        assertTrue(guvenliAlan.acildiMi(), "Güvenli alan sayfası açılmadı");
        assertEquals("Secure Area", guvenliAlan.sayfaBasligi());
    }

    @Then("{string} mesajını görmeliyim")
    public void mesajiniGormeliyim(String beklenenMesaj) {
        String mesaj = girisSayfasi.bildirim();
        assertTrue(mesaj.contains(beklenenMesaj),
                "Beklenen mesaj: '" + beklenenMesaj + "', gelen: '" + mesaj + "'");
    }
}
