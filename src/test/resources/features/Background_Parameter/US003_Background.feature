@US003


  Feature: US003 Amazon testi
    Scenario: TC01 arama kutusunda iphone aratılır
      Given kullanıcı amazon sayfasına gider
      When arama kutusunda iphone aratılır
      And sayfayı kapatır


      Scenario: TC02 arama kutusunda samsung aratılır
        Given kullanıcı amazon sayfasına gider
        When arama kutusunda samsung aratılır
        And sayfayı kapatır



        Scenario: TC03 arama kutusunda nokia aratılır
          Given kullanıcı amazon sayfasına gider
          When  arama kutusunda samsung aratılır
          And sayfayı kapatır