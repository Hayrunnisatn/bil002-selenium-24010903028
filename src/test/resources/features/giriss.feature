Feature: Giriş
  Kullanıcı geçerli bilgilerle güvenli alana girebilmeli,
  geçersiz bilgilerde hata mesajı görmeli

  Scenario: Geçerli bilgilerle giriş yapılır
    Given giriş sayfasındayım
    When "tomsmith" kullanıcı adı ve "SuperSecretPassword!" şifresiyle giriş yaparım
    Then güvenli alan sayfasını görmeliyim
    And "You logged into a secure area!" mesajını görmeliyim