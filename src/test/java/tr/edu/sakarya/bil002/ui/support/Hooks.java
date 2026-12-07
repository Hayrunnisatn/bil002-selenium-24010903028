package tr.edu.sakarya.bil002.ui.support;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Her senaryodan once tarayiciyi acar, sonra kapatir.
 * Senaryo basarisiz olursa ekran goruntusu alir: hem Cucumber HTML raporuna eklenir
 * hem de target/ekran-goruntuleri/ klasorune kaydedilir.
 */
public class Hooks {

    private static final Path EKRAN_GORUNTU_KLASORU = Path.of("target", "ekran-goruntuleri");
    private static final DateTimeFormatter ZAMAN = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    @Before
    public void tarayiciyiAc() {
        DriverFactory.baslat();
    }

    @After
    public void tarayiciyiKapat(Scenario senaryo) {
        try {
            if (senaryo.isFailed() && DriverFactory.acikMi()) {
                byte[] png = ((TakesScreenshot) DriverFactory.driver()).getScreenshotAs(OutputType.BYTES);
                senaryo.attach(png, "image/png", "hata-ekrani");
                kaydet(senaryo.getName(), png);
            }
        } finally {
            DriverFactory.kapat();
        }
    }

    private void kaydet(String senaryoAdi, byte[] png) {
        String dosyaAdi = senaryoAdi.replaceAll("[^a-zA-Z0-9_-]+", "_") + "_" + LocalDateTime.now().format(ZAMAN) + ".png";
        try {
            Files.createDirectories(EKRAN_GORUNTU_KLASORU);
            Files.write(EKRAN_GORUNTU_KLASORU.resolve(dosyaAdi), png);
        } catch (IOException e) {
            System.err.println("Ekran goruntusu kaydedilemedi: " + e.getMessage());
        }
    }
}
