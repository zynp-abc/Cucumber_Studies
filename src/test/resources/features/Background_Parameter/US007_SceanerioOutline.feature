@US007

Feature: US007 BlueRentalCar login işlemi

  Scenario Outline: TC01 kullanıcı tum manager login bilgileriyle giriş yapabilmeli

    Given kullanıcı "https://www.bluerentalcars.com/" sayfasına gider
    When login butonuna tıklar
    And kullanıcı "<email>" ve "<password>" bilgilerini girer
   # Then login olduğunu doğrular
    And sayfayı kapatır
    Examples:
      | email                         | password |
      | ayhancan@bluerentalcars.com   | ayhan    |
      | beyhancan@bluerentalcars.com  | beyhan   |
      | sam.walker@bluerentalcars.com | sami     |