@US006

Feature: US00 Google testi SceanerioOutline

  Scenario Outline: TC01 google sayfasında arama kutusunda araç aratılır
    Given kullanıcı "https://google.com" sayfasına gider
    When google arama kutusunda "<araclar>" aratılır
   # Then sayfa başlığının "<araclar>" içerdiğini test eder
   # But kullanıcı 2 saniye bekler
    And sayfayı kapatır
    Examples:
      | araclar |
      | volvo   |
      | ford    |
      | tofaş   |


