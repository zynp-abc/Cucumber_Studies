
  @US004

    Feature: US004 Amazon testi

      Background:
        Given kullanıcı "https://www.amazon.com" sayfasına gider

        Scenario: TC01 arama kutusnda iphone aratılır
          When arama kutusunda "iphone" aratılır
          And sayfayı kapatır



      Scenario: TC02 arama kutusnda nokia aratılır
        When arama kutusunda "nokia" aratılır
        And sayfayı kapatır



      Scenario: TC03 arama kutusnda samsung aratılır
        When arama kutusunda "samsung" aratılır
        And sayfayı kapatır




