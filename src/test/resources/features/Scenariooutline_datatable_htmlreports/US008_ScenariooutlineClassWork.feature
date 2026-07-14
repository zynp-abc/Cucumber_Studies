  #https://editor.datatables.net

    @US008

  Feature: US008 DataTables Testi

    Scenario Outline: TC01 DataTables veri girişi
     Given kullanıcı "https://editor.datatables.net" sayfasına gider
    #  When kullanıcı sayfadaki tabloda new butonuna basar
     # And kullanıcı verilen bilgileri girer "<First name>","<Last name>","<Position>","<extension>", "<Office>","<Start date>","<salary>"
    #  And create butonuna basar
    #  And kullanıcı search bölümüne "<First name>" bilgisini girer
     # Then kullanıcı "<First name>" başarılı bir kayıt yapıldığını doğrular
      And sayfayı kapatır
      Examples:
        | First name | Last name | Position    | extension | Office | Start date | salary |
        | jhon       | smith     | tester      | NYC       | 2134   | 2023-02-25 | 80000  |
        | sam        | walton    | businessman | LA        | 5262   | 2021-02-21 | 200000 |
        | nancy      | brown     | developer   | Dallas    | 2346   | 2022-02-26 | 85000  |

