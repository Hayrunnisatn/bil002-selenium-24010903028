package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.ui.pages.DynamicControlsPage;
import tr.edu.sakarya.bil002.ui.pages.DynamicLoadingPage;
import tr.edu.sakarya.bil002.ui.support.DriverFactory;

/** dinamik_icerik.feature adimlari. */
public class DinamikIcerikAdimlari {

    private DynamicLoadingPage yukleme() {
        return new DynamicLoadingPage(DriverFactory.driver());
    }

    private DynamicControlsPage kontroller() {
        return new DynamicControlsPage(DriverFactory.driver());
    }

    // ---- Dynamic Loading ----

    @Given("dinamik yükleme örnek {int} sayfasındayım")
    public void dinamikYuklemeSayfasindayim(int ornek) {
        yukleme().ac(ornek);
    }

    @Given("sonuç metni henüz görünmüyor")
    public void sonucMetniHenuzGorunmuyor() {
        assertFalse(yukleme().sonucSimdiGorunuyorMu(), "Sonuç metni daha baştan görünüyor");
    }

    @When("başlat butonuna basarım")
    public void baslatButonunaBasarim() {
        yukleme().baslat();
    }

    @Then("{string} sonuç metnini görmeliyim")
    public void sonucMetniniGormeliyim(String beklenen) {
        assertEquals(beklenen, yukleme().sonucMetni());
    }

    @Then("yükleniyor göstergesi kaybolmuş olmalı")
    public void yukleniyorGostergesiKaybolmusOlmali() {
        assertTrue(yukleme().yukleniyorGostergesiKayboldu(), "Yükleniyor göstergesi hâlâ görünüyor");
    }

    // ---- Dynamic Controls ----

    @Given("dinamik kontroller sayfasındayım")
    public void dinamikKontrollerSayfasindayim() {
        kontroller().ac();
    }

    @When("onay kutusunu kaldırırım")
    public void onayKutusunuKaldiririm() {
        kontroller().onayKutusunuKaldir();
    }

    @When("onay kutusunu geri eklerim")
    public void onayKutusunuGeriEklerim() {
        kontroller().onayKutusunuGeriEkle();
    }

    @Then("onay kutusu mesajı {string} olmalı")
    public void onayKutusuMesajiOlmali(String beklenen) {
        assertTrue(kontroller().onayMesajiGelirMi(beklenen), "Beklenen mesaj gelmedi: " + beklenen);
    }

    @Then("onay kutusu sayfada olmamalı")
    public void onayKutusuSayfadaOlmamali() {
        assertFalse(kontroller().onayKutusuSayfadaMi(), "Onay kutusu hâlâ sayfada");
    }

    @Then("onay kutusu sayfada olmalı")
    public void onayKutusuSayfadaOlmali() {
        assertTrue(kontroller().onayKutusuSayfadaMi(), "Onay kutusu sayfada yok");
    }

    @Given("metin kutusu devre dışı olmalı")
    public void metinKutusuDevreDisiOlmali() {
        assertFalse(kontroller().metinKutusuEtkinMi(), "Metin kutusu baştan etkin");
    }

    @When("metin kutusunu etkinleştiririm")
    public void metinKutusunuEtkinlestiririm() {
        kontroller().metinKutusunuEtkinlestir();
    }

    @Then("metin kutusu mesajı {string} olmalı")
    public void metinKutusuMesajiOlmali(String beklenen) {
        assertTrue(kontroller().metinMesajiGelirMi(beklenen), "Beklenen mesaj gelmedi: " + beklenen);
    }

    @Then("metin kutusuna {string} yazabilmeliyim")
    public void metinKutusunaYazabilmeliyim(String metin) {
        DynamicControlsPage sayfa = kontroller();
        sayfa.metinKutusunaYaz(metin);
        assertEquals(metin, sayfa.metinKutusundakiDeger());
    }
}
