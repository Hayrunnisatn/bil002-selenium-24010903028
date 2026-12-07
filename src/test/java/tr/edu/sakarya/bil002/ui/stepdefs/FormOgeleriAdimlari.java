package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.ui.pages.CheckboxesPage;
import tr.edu.sakarya.bil002.ui.pages.DropdownPage;
import tr.edu.sakarya.bil002.ui.support.DriverFactory;

/** form_ogeleri.feature adimlari. */
public class FormOgeleriAdimlari {

    private DropdownPage menu() {
        return new DropdownPage(DriverFactory.driver());
    }

    private CheckboxesPage kutular() {
        return new CheckboxesPage(DriverFactory.driver());
    }

    @Given("açılır menü sayfasındayım")
    public void acilirMenuSayfasindayim() {
        menu().ac();
    }

    @When("açılır menüden {string} seçerim")
    public void acilirMenudenSecerim(String secenek) {
        menu().sec(secenek);
    }

    @Then("seçili seçenek {string} olmalı")
    public void seciliSecenekOlmali(String beklenen) {
        assertEquals(beklenen, menu().seciliSecenek());
    }

    @Given("onay kutuları sayfasındayım")
    public void onayKutulariSayfasindayim() {
        CheckboxesPage sayfa = kutular().ac();
        assertEquals(2, sayfa.kutuSayisi(), "Sayfada 2 onay kutusu bekleniyordu");
    }

    @Given("{int}. onay kutusu işaretsiz, {int}. onay kutusu işaretli olmalı")
    public void isaretsizVeIsaretliOlmali(int isaretsiz, int isaretli) {
        CheckboxesPage sayfa = kutular();
        assertFalse(sayfa.isaretliMi(isaretsiz), isaretsiz + ". kutu işaretli olmamalıydı");
        assertTrue(sayfa.isaretliMi(isaretli), isaretli + ". kutu işaretli olmalıydı");
    }

    @Then("{int}. onay kutusu işaretli, {int}. onay kutusu işaretsiz olmalı")
    public void isaretliVeIsaretsizOlmali(int isaretli, int isaretsiz) {
        isaretsizVeIsaretliOlmali(isaretsiz, isaretli);
    }

    @When("{int}. onay kutusunu işaretlerim")
    public void onayKutusunuIsaretlerim(int sira) {
        kutular().isaretle(sira);
    }

    @When("{int}. onay kutusunun işaretini kaldırırım")
    public void onayKutusununIsaretiniKaldiririm(int sira) {
        kutular().isaretiKaldir(sira);
    }
}
