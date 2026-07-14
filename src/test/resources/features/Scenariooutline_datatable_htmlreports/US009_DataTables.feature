@US009

Feature: US009 google testi

  Scenario: US009 google sayfasında arama yapılır

    Given kullanıcı "https://google.com" sayfasına gider
    When kullanıcı verilen bilgilerle arama yapar
      | volvo |
      | audi  |
      | tofaş |
    And sayfayı kapatır


@US0101

  Scenario: TC02 google sayfasında arama yapılır

    Given kullanıcı "https://google.com" sayfasına gider
    When kullanıcı verilen bilgilerle arama yapar (ikinci yol)
      | volvo |
      | audi  |
      | tofaş |
    And sayfayı kapatır