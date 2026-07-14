@US005

  Feature: US005 Google testi

    Scenario: TC01 google sayfasında arama kutusunda araç aratılır
      Given kullanıcı "https://google.com" sayfasına gider
      When google arama kutusunda "volvo" aratılır
      Then sayfa başlığının "volvo" içerdiğini test eder
      But kullanıcı 2 saniye bekler
      And sayfayı kapatır


    Scenario: TC02 google sayfasında arama kutusunda araç aratılır
      Given kullanıcı "https://google.com" sayfasına gider
      When google arama kutusunda "toyota" aratılır
      Then sayfa başlığının "toyota" içerdiğini test eder
      But kullanıcı 2 saniye bekler
      And sayfayı kapatır



    Scenario: TC03 google sayfasında arama kutusunda araç aratılır
      Given kullanıcı "https://google.com" sayfasına gider
      When google arama kutusunda "tofaş" aratılır
      Then sayfa başlığının "tofaş" içerdiğini test eder
      But kullanıcı 2 saniye bekler
      And sayfayı kapatır

