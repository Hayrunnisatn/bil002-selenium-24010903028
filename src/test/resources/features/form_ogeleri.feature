Feature: Form öğeleri
  Kullanıcı açılır menüden seçim yapabilmeli ve onay kutularını işaretleyip kaldırabilmeli

  Scenario: Açılır menüde başlangıçta seçim yapılmamış
    Given açılır menü sayfasındayım
    Then seçili seçenek "Please select an option" olmalı

  Scenario Outline: Açılır menüden seçenek seçilir
    Given açılır menü sayfasındayım
    When açılır menüden "<secenek>" seçerim
    Then seçili seçenek "<secenek>" olmalı

    Examples:
      | secenek  |
      | Option 1 |
      | Option 2 |

  Scenario: Onay kutularının durumu değiştirilir
    Given onay kutuları sayfasındayım
    And 1. onay kutusu işaretsiz, 2. onay kutusu işaretli olmalı
    When 1. onay kutusunu işaretlerim
    And 2. onay kutusunun işaretini kaldırırım
    Then 1. onay kutusu işaretli, 2. onay kutusu işaretsiz olmalı
