Feature: Dinamik içerik
  Sayfada sonradan yüklenen, eklenen, silinen ya da etkinleşen öğeler
  sabit süre beklenmeden, öğe hazır olana kadar beklenerek doğrulanmalı

  Scenario Outline: Başlat butonundan sonra yüklenen metin görünür
    Given dinamik yükleme örnek <ornek> sayfasındayım
    And sonuç metni henüz görünmüyor
    When başlat butonuna basarım
    Then "Hello World!" sonuç metnini görmeliyim
    And yükleniyor göstergesi kaybolmuş olmalı

    Examples:
      | ornek | aciklama                                  |
      | 1     | öğe sayfada var ama gizli                 |
      | 2     | öğe sayfada yok, sonradan oluşturuluyor   |

  Scenario: Onay kutusu kaldırılır ve geri eklenir
    Given dinamik kontroller sayfasındayım
    When onay kutusunu kaldırırım
    Then onay kutusu mesajı "It's gone!" olmalı
    And onay kutusu sayfada olmamalı
    When onay kutusunu geri eklerim
    Then onay kutusu mesajı "It's back!" olmalı
    And onay kutusu sayfada olmalı

  Scenario: Devre dışı metin kutusu etkinleştirilip kullanılır
    Given dinamik kontroller sayfasındayım
    And metin kutusu devre dışı olmalı
    When metin kutusunu etkinleştiririm
    Then metin kutusu mesajı "It's enabled!" olmalı
    And metin kutusuna "Merhaba Selenium" yazabilmeliyim
