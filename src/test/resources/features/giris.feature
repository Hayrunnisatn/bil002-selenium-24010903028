Feature: Giriş
  Kullanıcı geçerli bilgilerle güvenli alana girebilmeli,
  geçersiz bilgilerde hata mesajı görmeli ve giriş yapmadan güvenli alana erişememeli

  Scenario: Geçerli bilgilerle giriş yapılır
    Given giriş sayfasındayım
    When "tomsmith" kullanıcı adı ve "SuperSecretPassword!" şifresiyle giriş yaparım
    Then güvenli alan sayfasını görmeliyim
    And "You logged into a secure area!" mesajını görmeliyim

  Scenario: Giriş yapan kullanıcı çıkış yapar
    Given giriş sayfasındayım
    And "tomsmith" kullanıcı adı ve "SuperSecretPassword!" şifresiyle giriş yaparım
    When güvenli alandan çıkış yaparım
    Then giriş sayfasına dönmeliyim
    And "You logged out of the secure area!" mesajını görmeliyim

  Scenario: Giriş yapmadan güvenli alana erişilemez
    When giriş yapmadan güvenli alan sayfasını açmaya çalışırım
    Then giriş sayfasına dönmeliyim
    And "You must login to view the secure area!" mesajını görmeliyim

  Scenario Outline: Geçersiz bilgilerle giriş reddedilir
    Given giriş sayfasındayım
    When "<kullanici>" kullanıcı adı ve "<sifre>" şifresiyle giriş yaparım
    Then giriş sayfasında kalmalıyım
    And "<mesaj>" mesajını görmeliyim

    Examples:
      | durum                    | kullanici   | sifre                | mesaj                     |
      | yanlış kullanıcı adı     | ayse        | SuperSecretPassword! | Your username is invalid! |
      | yanlış şifre             | tomsmith    | yanlisSifre123       | Your password is invalid! |
      | boş kullanıcı adı        |             | SuperSecretPassword! | Your username is invalid! |
      | boş şifre                | tomsmith    |                      | Your password is invalid! |
      | büyük harfli kullanıcı   | TOMSMITH    | SuperSecretPassword! | Your username is invalid! |
