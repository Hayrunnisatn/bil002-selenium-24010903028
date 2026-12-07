# BIL 002 – Kısım 2: Selenium + Cucumber ile Web Otomasyonu

[![UI Testleri](https://github.com/Hayrunnisatn/bil002-selenium-24010903028/actions/workflows/ui-testleri.yml/badge.svg)](https://github.com/Hayrunnisatn/bil002-selenium-24010903028/actions/workflows/ui-testleri.yml)

**Öğrenci:** Hayrunnisa Tan (24010903028)
**Ders:** BIL 002 Yazılım Doğrulama ve Sınama – Dönem Projesi, Kısım 2
**Kısım 1 reposu:** https://github.com/Hayrunnisatn/bil002-bankaccount-24010903028

Bu repo, gerçek bir Chrome tarayıcısını Selenium WebDriver ile süren ve senaryoları Cucumber/Gherkin
iş diliyle yazılmış uçtan uca (E2E) UI testlerini içerir. Yapı Page Object Model (POM) desenine göre kurulmuştur.

## Test edilen site

**https://the-internet.herokuapp.com** – Selenium'un geliştiricilerinden biri tarafından UI otomasyonu
alıştırması için hazırlanmış, herkese açık bir deneme sitesi.

**Neden seçildi?**
- Otomasyon için tasarlanmış, reklam ve açılır pencere içermeyen, uzun süredir kararlı bir site.
- Kayıt gerektirmez; giriş sayfası demo hesabını (`tomsmith` / `SuperSecretPassword!`) kendisi verir.
  Gerçek kişisel hesap veya CAPTCHA/2FA/ödeme akışı yoktur.
- Sonradan yüklenen, eklenen, silinen ve etkinleşen öğeler (Dynamic Loading, Dynamic Controls) içerdiği için
  açık bekleme (`WebDriverWait`) stratejisini göstermeye çok uygundur.

## Test edilen akışlar

| Sayfa | Adres | Akış |
|---|---|---|
| Giriş / Güvenli alan | `/login`, `/secure` | Geçerli giriş, çıkış, giriş yapmadan erişim, geçersiz bilgilerle giriş |
| Dinamik yükleme | `/dynamic_loading/1`, `/dynamic_loading/2` | Butona basınca birkaç saniye sonra görünen / oluşturulan metin |
| Dinamik kontroller | `/dynamic_controls` | Onay kutusunu kaldırma–geri ekleme, devre dışı metin kutusunu etkinleştirme |
| Açılır menü | `/dropdown` | Varsayılan durum, seçenek seçme |
| Onay kutuları | `/checkboxes` | İşaretleme ve işaret kaldırma |

## Senaryolar

| Feature dosyası | Senaryo (çalıştırma) | Pozitif / Negatif | Scenario Outline |
|---|---|---|---|
| `giris.feature` | 4 senaryo (8 çalıştırma) | 2 pozitif, 6 negatif | ✔ Geçersiz bilgilerle giriş (5 örnek) |
| `dinamik_icerik.feature` | 3 senaryo (4 çalıştırma) | 4 pozitif | ✔ Dinamik yükleme örnek 1 ve 2 |
| `form_ogeleri.feature` | 3 senaryo (4 çalıştırma) | 4 pozitif | ✔ Açılır menü seçenekleri (2 örnek) |
| **Toplam** | **10 senaryo, 16 çalıştırma** | 10 pozitif, 6 negatif | 3 Scenario Outline |

## Proje yapısı

```
src/test/
├── java/tr/edu/sakarya/bil002/ui/
│   ├── pages/        ← Page Object sınıfları (locator + eylemler)
│   │   ├── BasePage.java             ortak WebDriverWait metotları, bildirim kutusu
│   │   ├── LoginPage.java            giriş formu
│   │   ├── SecureAreaPage.java       güvenli alan, çıkış
│   │   ├── DynamicLoadingPage.java   Start butonu, yükleniyor göstergesi, sonuç metni
│   │   ├── DynamicControlsPage.java  onay kutusu ve metin kutusu kontrolleri
│   │   ├── DropdownPage.java         açılır menü (Select)
│   │   └── CheckboxesPage.java       onay kutuları
│   ├── stepdefs/     ← Gherkin adım tanımları (locator içermez, yalnızca page metotlarını çağırır)
│   │   ├── GirisAdimlari.java
│   │   ├── DinamikIcerikAdimlari.java
│   │   └── FormOgeleriAdimlari.java
│   ├── support/
│   │   ├── DriverFactory.java        Chrome'u açar/kapatır (headless seçeneği)
│   │   └── Hooks.java                her senaryoda tarayıcı aç/kapat, hata olursa ekran görüntüsü
│   └── runner/
│       └── CucumberTestRunner.java   @Suite + @SelectClasspathResource("features")
└── resources/
    ├── features/     ← giris.feature, dinamik_icerik.feature, form_ogeleri.feature
    └── junit-platform.properties
```

## Bekleme stratejisi

- **Yalnızca açık bekleme** kullanılır: `WebDriverWait` + `ExpectedConditions` (en fazla 15 sn).
- **`Thread.sleep` hiçbir yerde kullanılmaz**; örtük bekleme (implicit wait) 0'a ayarlanmıştır.
- Bekleme metotları `BasePage`'te toplanmıştır: öğe görünür / tıklanabilir olana, kaybolana, metni gelene veya
  adres değişene kadar beklenir. Örnek: Dynamic Loading'de sonuç metni görünene kadar, Dynamic Controls'ta onay
  kutusu sayfadan silinene ve "It's gone!" mesajı gelene kadar beklenir.

## Çalıştırma

Gereksinimler: Java 17, Maven 3.9+, Google Chrome. Sürücü (chromedriver) Selenium Manager tarafından otomatik indirilir.

```bash
mvn test                      # tarayıcı görünür şekilde
mvn test -Dheadless=true      # tarayıcı penceresi açılmadan (CI'da bu kullanılır)
```

**Raporlar**
- Cucumber HTML raporu: `target/cucumber-rapor/cucumber.html`
- Başarısız senaryoların ekran görüntüleri: `target/ekran-goruntuleri/` (ayrıca HTML rapora eklenir)

**Sürekli entegrasyon:** Her push'ta GitHub Actions testleri headless Chrome ile çalıştırır ve Cucumber HTML
raporunu çalışmanın "Artifacts" bölümüne yükler (`.github/workflows/ui-testleri.yml`).

## Kullanılan teknolojiler

Java 17 · Maven · Selenium WebDriver 4.25 · Cucumber-JVM 7.18 (`cucumber-java`, `cucumber-junit-platform-engine`) ·
JUnit 5 Platform Suite · Google Chrome
